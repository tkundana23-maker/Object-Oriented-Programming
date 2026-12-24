/*import java.util.Scanner;

public class basics {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
// getting string input
        System.out.print("enter your name: ");
        String mystring = input.next();
        System.out.println("name entered: " + mystring);
//getting float input
        System.out.print("enter your float number: ");
        float myfloat = input.nextFloat();
        System.out.println("float number entered: " + myfloat);
//getting double input
        System.out.print("enter your double number: ");
        double mydouble = input.nextDouble();
        System.out.println("double number entered: " + mydouble);
        input.close();
    }*/

import java.util.Scanner;
public class basics {
            public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            // taking restaurant name as input- string
            System.out.print("enter your restaurant name: ");
            String mystring = input.next();
            
            // taking total bill amount as input- float
            System.out.print("enter your total bill amount: ");
            float myfloat = input.nextFloat();
            
            // taking tip percentage as input- double
            System.out.print("enter your tip percentage: ");
            double mydouble = input.nextDouble();
            
            // total no. of people sharing the bill- int
            System.out.print("enter total no. of people sharing the bill: ");
            int myint = input.nextInt();
            
            // calculating tip amount
            double tipAmount = myfloat * (mydouble / 100);
            
            // printing a receipt showing the restaurant name, total bill amount, tip percentage, tip amount and total amount to be paid by each person
            System.out.println("********** RECEIPT **********");
            System.out.println("restaurant name: " + mystring);
            System.out.println("total bill amount: " + myfloat);
            System.out.println("tip percentage: " + mydouble);
            System.out.println("tip amount: " + tipAmount);
            System.out.println("no. of people sharing the bill: " + myint);
            double totalAmount = myfloat + tipAmount;
            System.out.println("total amount to be paid: " + totalAmount);
            double amountPerPerson = totalAmount / myint;
            System.out.println("amount to be paid by each person: " + amountPerPerson);
            
            input.close();
        }
    }

    
