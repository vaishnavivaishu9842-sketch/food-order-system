import java.sql.Connection; 
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DBUtil db = new DBUtil();
        foodOrder fd = new foodOrder();
        try {
            Connection con = db.getConnection();
            int choice = 0;

            if(con != null){
                
                do {
                    System.out.println("Welcome to foodOrder System");
                System.out.println("1. Add Customers");
                System.out.println("2. View All Customers");
                System.out.println("3. update Customers");
                System.out.println("4. delete Customers");
                System.out.println("5. totalOrder Customers");
                System.out.println("6. limitquantityCustomers");
                System.out.println("7. highestprice Customers");
                System.out.println("8. Exit");
               
                    choice = sc.nextInt();
                    switch (choice) {
                        case 1:
                            fd.addcustomers(con);
                            break;
                          case 2:
                            fd.viewCustomers(con);
                            break;   
                        case 3:
                            fd.updatecustomers(con);
                            break;
                        case 4:
                            fd.deletecustomers(con);
                            break;
                        case 5:
                            fd.totalOrdercustomers(con);
                            break;
                        case 6:
                            fd.limitquantitycustomers(con);
                            break;
                        case 7:
                            fd.highestpricecustomers(con);
                            break;
                        case 8:
                            System.exit(0);
                        default:
                            System.out.println("Invalid Choice");
                            break;
                    }
                } while (choice != 8);
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}



class foodOrder {
    Scanner sc=new Scanner(System.in); 

    public void addcustomers(Connection con) {
   String sql="insert into customers(cus_name,phone,address,item_ordered,quantity,tot_price,status)value(?,?,?,?,?,?,?)";
   
   System.out.println("cus_name,phone,address,item_ordered,quantity,total_price,status");
   String cus_name=sc.nextLine();
   int phone=sc.nextInt();
    sc.nextLine();
    String address=sc.nextLine();
    String item_ordered=sc.nextLine();
    int quantity=sc.nextInt();
    int total_price=sc.nextInt();
    sc.nextLine();
    String status=sc.nextLine();

    try{
        PreparedStatement pr=con.prepareStatement(sql);
        pr.setString(1,cus_name);
        pr.setInt(2,phone);
        pr.setString(3,address);
        pr.setString(4,item_ordered);
        pr.setInt(5,quantity);
        pr.setInt(6,total_price);
        pr.setString(7,status);
          
        int resultRow = pr.executeUpdate();
        System.out.println("Succesfully inserted:"+resultRow);
    }catch(Exception e){
        System.out.println(e);
    }
    }  
    

    public void viewCustomers(Connection con){
        String sql="select cus_name,phone,address,item_ordered,quantity,tot_price,status from customers";
            try{
                PreparedStatement pr=con.prepareStatement(sql);
                ResultSet rs=pr.executeQuery();
                while(rs.next()){
                    System.out.println(
                        rs.getString("cus_name")+"|"+
                        rs.getInt("phone")+"|"+
                        rs.getString("address")+"|"+
                        rs.getString("item_ordered")+"|"+
                        rs.getInt( "quantity")+"|"+
                        rs.getInt("tot_price")+"|"+
                        rs.getString("status")+"|");
                }
            }catch(Exception e){
                System.out.println(e);
            }
  }

    
    public void updatecustomers(Connection con) {
         String sql="update customers set cus_name=? where  id=?";
    System.out.println("Enter cus_name,id");
    String name=sc.nextLine();
     int id=sc.nextInt();
    try{
      PreparedStatement pr=con.prepareStatement(sql);
      pr.setString(1,name);
      pr.setInt(2,id);
        int resultRow=pr.executeUpdate();
        System.out.println("updated rows are"+resultRow);
    }catch(Exception e){
        System.out.println(e);
    }
    }
    public void deletecustomers(Connection con) {
        String sql="delete from customers where id=?";
        System.out.println("Enter id of for delete");
        int id=sc.nextInt();
    try{
        PreparedStatement pr=con.prepareStatement(sql);
        pr.setInt(1,id);
        int resultRow=pr.executeUpdate();
        System.out.println("Deleted row are "+resultRow);
    }catch(Exception e){
        System.out.println(e);
    }
    }

    public void totalOrdercustomers(Connection con) {
     String sql="select sum(quantity)from customers";
     try{
        PreparedStatement pr=con.prepareStatement(sql);
        ResultSet rs=pr.executeQuery();
        while(rs.next()){
        int tot=rs.getInt(1);
        System.out.println("Total orders: "+tot);   
     
    }}catch(Exception e){
        System.out.println(e);
    }
    }

    public void limitquantitycustomers(Connection con) {
     String sql="select cus_name,quantity from customers where id=?";
      System.out.print("Enter id:");
         
           int id=sc.nextInt();
     try{
        PreparedStatement pr=con.prepareStatement(sql); 
         pr.setInt(1,id);
        ResultSet rs=pr.executeQuery();
        int quantity=0;
            while(rs.next()){
                quantity=rs.getInt("quantity");
         if(quantity>5){
           System.out.println("limit is only 5 ");
         }else{
            System.out.println("order placed"); 
         }
        }   
     }catch(Exception e){
        System.out.println(e);
     }
    }
    
    public void highestpricecustomers(Connection con) {
   String sql="SELECT *from customers order by tot_price desc limit 1";
   try{
        PreparedStatement pr=con.prepareStatement(sql);
        ResultSet rs=pr.executeQuery();
        while(rs.next()){
         System.out.println(rs.getString("id")+"|"+
                rs.getString("cus_name")+"|"+
                 rs.getInt("tot_price"));
   }
}catch(Exception e){
    System.out.println(e);
   }
}
}




 
 