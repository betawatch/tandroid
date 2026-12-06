// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class q74 {
    public final double a;
    public final p74 b = new p74(9.0d);
    public final p74 c = new p74(3.0d);
    public final p74 d = new p74(9.0d);

    public q74(double d) {
        this.a = d;
    }

    public final double a() {
        p74 p74Var = this.c;
        return p74Var.c >= 0.001d ? Math.min(p74Var.a(), this.b.a()) : this.a;
    }

    public final double b() {
        p74 p74Var = this.d;
        if (p74Var.c >= 0.001d) {
            return p74Var.a();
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
