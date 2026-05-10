import java.util.Scanner;
public class FirstClass {
    public static void main(String[] args) {
        int a, b, area;
        System.out.println("Enter the value of a and b");
        Scanner sc = new Scanner(System.in);
        a = sc.nextInt();
        b = sc.nextInt();
        area = 2* a * b;
        System.out.println("the sum of a and b is " + area);
    }
}
