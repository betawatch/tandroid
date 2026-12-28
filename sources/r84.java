// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class r84 {
    public final double a;
    public final q84 b = new q84(9.0d);
    public final q84 c = new q84(3.0d);
    public final q84 d = new q84(9.0d);

    public r84(double d) {
        this.a = d;
    }

    public final double a() {
        q84 q84Var = this.c;
        return q84Var.c >= 0.001d ? Math.min(q84Var.a(), this.b.a()) : this.a;
    }

    public final double b() {
        q84 q84Var = this.d;
        if (q84Var.c >= 0.001d) {
            return q84Var.a();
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
