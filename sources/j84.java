// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class j84 {
    public final double a;
    public final i84 b = new i84(9.0d);
    public final i84 c = new i84(3.0d);
    public final i84 d = new i84(9.0d);

    public j84(double d) {
        this.a = d;
    }

    public final double a() {
        i84 i84Var = this.c;
        return i84Var.c >= 0.001d ? Math.min(i84Var.a(), this.b.a()) : this.a;
    }

    public final double b() {
        i84 i84Var = this.d;
        if (i84Var.c >= 0.001d) {
            return i84Var.a();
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
