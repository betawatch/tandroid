// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class h84 {
    public final double a;
    public final g84 b = new g84(9.0d);
    public final g84 c = new g84(3.0d);
    public final g84 d = new g84(9.0d);

    public h84(double d) {
        this.a = d;
    }

    public final double a() {
        g84 g84Var = this.c;
        return g84Var.c >= 0.001d ? Math.min(g84Var.a(), this.b.a()) : this.a;
    }

    public final double b() {
        g84 g84Var = this.d;
        if (g84Var.c >= 0.001d) {
            return g84Var.a();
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
