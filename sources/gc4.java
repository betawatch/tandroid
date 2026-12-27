// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class gc4 {
    public final double a;
    public final fc4 b = new fc4(9.0d);
    public final fc4 c = new fc4(3.0d);
    public final fc4 d = new fc4(9.0d);

    public gc4(double d) {
        this.a = d;
    }

    public final double a() {
        fc4 fc4Var = this.c;
        return fc4Var.c >= 0.001d ? Math.min(fc4Var.a(), this.b.a()) : this.a;
    }

    public final double b() {
        fc4 fc4Var = this.d;
        if (fc4Var.c >= 0.001d) {
            return fc4Var.a();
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
