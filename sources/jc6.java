// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jc6 {
    public final /* synthetic */ byte a;
    public double b;
    public double c;
    public double d;
    public double e;

    public jc6(double d, double d2, double d3, double d4) {
        this.a = (byte) 1;
        this.b = d;
        this.c = Math.toRadians(d2);
        this.d = Math.toRadians(d3);
        this.e = d4;
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                return "RectD{left=" + this.b + ", top=" + this.c + ", right=" + this.d + ", bottom=" + this.e + '}';
            default:
                return super.toString();
        }
    }
}
