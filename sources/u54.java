// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class u54 {
    public final double a;
    public final t54 b = new t54(9.0d);
    public final t54 c = new t54(3.0d);
    public final t54 d = new t54(9.0d);

    public u54(double d) {
        this.a = d;
    }

    public final double a() {
        t54 t54Var = this.c;
        return t54Var.c >= 0.001d ? Math.min(t54Var.a(), this.b.a()) : this.a;
    }

    public final double b() {
        t54 t54Var = this.d;
        if (t54Var.c >= 0.001d) {
            return t54Var.a();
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
