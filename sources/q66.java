// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class q66 {
    public final /* synthetic */ byte a;
    public double b;
    public double c;
    public double d;
    public double e;

    public q66(double d, double d2, double d3, double d4) {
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
