public class HomeWork02 {

    private static int total_number;
    protected static int last_result;
    public  String my_calculator;

 public static int add( int num1 , int num2){
     int sum;

     sum = num1 + num2;
     last_result = sum;
     total_number+=1;
     return sum;

 }

    public static int subtract( int num1 , int num2){
        int subtract;

        subtract = num1 - num2;
        last_result = subtract;
        total_number+=1;
        return subtract;


    }
    private static void resetCalculator(){
     last_result =0;
    }
    public static void monthlyReset(){
     resetCalculator();
    }
    static void  showTotalCalculations(){
        System.out.println(total_number);
    }
    static void showLastResult(){
              int local_result=0;
              System.out.println(local_result);
}

    public static void main(String[] args) {
//        System.out.println(HomeWork02.add(1,2));
//        HomeWork02 cal = new HomeWork02();
//        System.out.println( cal.add(1,2));
//        System.out.println(cal.subtract(5,1));
        System.out.println(add(1,2));
        System.out.println(subtract(5,1));
        System.out.println(last_result);
        showTotalCalculations();
        showLastResult();
//        cal.monthlyReset();
        monthlyReset();



    }
}
