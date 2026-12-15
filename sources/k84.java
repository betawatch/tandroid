// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class k84 {
    public final double a;
    public final j84 b = new j84(9.0d);
    public final j84 c = new j84(3.0d);
    public final j84 d = new j84(9.0d);

    public k84(double d) {
        this.a = d;
    }

    public final double a() {
        j84 j84Var = this.c;
        return j84Var.c >= 0.001d ? Math.min(j84Var.a(), this.b.a()) : this.a;
    }

    public final double b() {
        j84 j84Var = this.d;
        if (j84Var.c >= 0.001d) {
            return j84Var.a();
        }
        return 100.0d;
    }

    public final void c(double d, long j) {
        if (j <= 0) {
            return;
        }
        double max = (j * 8.0d) / (Math.max(d, 50.0d) / 1000.0d);
        this.c.b(1.0d, max);
        this.b.b(1.0d, max);
    }
}
