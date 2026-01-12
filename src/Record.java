import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Record{

    public static void main(String[] args1){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter Which is your choise: 1.Insert Record    2. Update Record    3.Delete Record   4. Select all Records");
        int choose = scan.nextInt();

        insertData(choose);
    }

    public static void insertData(int choose) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            //2.Connection1
            Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/studentdetail","root", "tanaya");


            switch(choose){
                case 1:
                    Scanner sc = new Scanner(System.in);
                    System.out.println("Enter Id ,Name, Age of student");

                    int       id = sc.nextInt();
                    String   name = sc.next();
                    int       age = sc.nextInt();
                    PreparedStatement stmt = con.prepareStatement("insert into studentdetail values(?,?,?)");
                    stmt.setInt(1, id);
                    stmt.setString(2, name);
                    stmt.setInt( 3,age);
                    int count = stmt.executeUpdate();
                    break;

                case 2:
                    Scanner s = new Scanner(System.in);
                    System.out.println("Enter id ");
                    int Id = s.nextInt();
                    int Age = s.nextInt();

                    PreparedStatement stmt1= con.prepareStatement("Update studentdetail set age=? where id =?");
                    stmt1.setInt(1,Id);
                    stmt1.setInt(2,Age);
                    int value = stmt1.executeUpdate();
                    break;

                case 3:
                    Scanner scan = new Scanner(System.in);
                    System.out.println(" Enter Id of student");
                    int IdStd = scan.nextInt();


                    PreparedStatement stmt2= con.prepareStatement("Delete from studentdetail where Id= ?");
                    stmt2.setInt(1,IdStd);
                    int val = stmt2.executeUpdate();
                    scan.close();
                    break;

                case 4:
                    stmt = con.prepareStatement("Select * from studentdetail");

                    //4.Execute Statement
                    ResultSet rs = stmt.executeQuery();

                    while (rs.next()) {
                        System.out.println(rs.getInt(1) + "  " + rs.getString(2) + "  " +
                                "  " + rs.getInt(3));
                    }
                    break;

            }} catch(Exception ex){
            ex.printStackTrace();
        }
    }
}