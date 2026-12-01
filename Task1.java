public class Task1 {
    public static void main(String[] args) {
        Vector3D v1=new Vector3D(1,2,3,3,3,7);
        Vector3D v2=new Vector3D(0,0,0,3,2,1);
        
        System.out.println("Вектор 1: "+v1.toString());
        System.out.println("Вектор 2: "+v2.toString());
        
        Vector3D sum=v1.add(v2);
        System.out.println("Сумма: "+sum.toString());
        
        Vector3D mult=v1.multiply(2);
        System.out.println("Умножение на 2: "+mult.toString());
        
        System.out.println("Скалярное произведение: "+v1.dotProduct(v2));
        System.out.println("Длина v1: "+v1.length());
    }
}

class Vector3D {
    private double x1, y1, z1;
    private double x2, y2, z2;
    
    public Vector3D(double x1, double y1, double z1, double x2, double y2, double z2) {
        this.x1=x1; this.y1=y1; this.z1=z1;
        this.x2=x2; this.y2=y2; this.z2=z2;
    }
    
    private double getDx() { return x2-x1; }
    private double getDy() { return y2-y1; }
    private double getDz() { return z2-z1; }

    public Vector3D add(Vector3D other) {
        double newDx=getDx()+other.getDx();
        double newDy=getDy()+other.getDy();
        double newDz=getDz()+other.getDz();
        return new Vector3D(x1, y1, z1, x1+newDx, y1+newDy, z1+newDz);
    }
    
    public Vector3D multiply(double k) {
        double newDx=getDx()*k;
        double newDy=getDy()*k;
        double newDz=getDz()*k;
        return new Vector3D(x1, y1, z1, x1+newDx, y1+newDy, z1+newDz);
    }
    
    public double dotProduct(Vector3D other) {
        return getDx()*other.getDx()+getDy()*other.getDy()+getDz()*other.getDz();
    }
    
    public double length() {
        return Math.sqrt(getDx()*getDx()+getDy()*getDy()+getDz()*getDz());
    }
    
    public String toString() {
        return "("+x1+","+y1+","+z1+") - ("+x2+","+y2+","+z2+")";
    }
}
