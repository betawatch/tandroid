// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class u74 {
    public final double a;
    public final t74 b = new t74(9.0d);
    public final t74 c = new t74(3.0d);
    public final t74 d = new t74(9.0d);

    public u74(double d) {
        this.a = d;
    }

    public final double a() {
        t74 t74Var = this.c;
        return t74Var.c >= 0.001d ? Math.min(t74Var.a(), this.b.a()) : this.a;
    }

    public final double b() {
        t74 t74Var = this.d;
        if (t74Var.c >= 0.001d) {
            return t74Var.a();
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
