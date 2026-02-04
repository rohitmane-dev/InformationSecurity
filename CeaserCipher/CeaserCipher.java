import java.util.*;

public class CeaserCipher{
    public static String encrypt(String input, int shift){
        int n = input.length();

        StringBuilder sb = new StringBuilder();
        if(n==0)return input;

        for(int i=0;i<n;i++){
            char c = input.charAt(i);
            //to get the actual position of that char in the alphabatical order
            //we have to find out it's asckii value - Reference of stating point
            // for Capita;l letter : A = 65 
            // for smaller letter : a = 97

            if(Character.isUpperCase(c)){
                int order = c-65;
                int newVal = (order+shift)%26+ 65;
                sb.append((char)newVal);
            }else if(Character.isLowerCase(c)){
                int order = c-97;
                int newVal = (order+shift)%26 + 97;
                sb.append((char)newVal);
            }else{
                sb.append(c);
            }
        }
        return sb.toString();
    }

    public static void p(String st){
        System.out.println(st);
    }

    public static void main(String[] args) {
        
        p("Enter your input to Encrypt");
        Scanner sc = new Scanner(System.in);
        
        String st = sc.nextLine();
        
        p("Enter your encyptionKey");
        int key = sc.nextInt();

        System.out.println(encrypt(st,key));





        sc.close();
    }


}