// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class r64 {
    public final double a;
    public final q64 b = new q64(9.0d);
    public final q64 c = new q64(3.0d);
    public final q64 d = new q64(9.0d);

    public r64(double d) {
        this.a = d;
    }

    public final double a() {
        q64 q64Var = this.c;
        return q64Var.c >= 0.001d ? Math.min(q64Var.a(), this.b.a()) : this.a;
    }

    public final double b() {
        q64 q64Var = this.d;
        if (q64Var.c >= 0.001d) {
            return q64Var.a();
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
