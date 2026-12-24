// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class r66 {
    public final /* synthetic */ byte a;
    public double b;
    public double c;
    public double d;
    public double e;

    public r66(double d, double d2, double d3, double d4) {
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
