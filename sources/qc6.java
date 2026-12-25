// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class qc6 {
    public final /* synthetic */ byte a;
    public double b;
    public double c;
    public double d;
    public double e;

    public qc6(double d, double d2, double d3, double d4) {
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
