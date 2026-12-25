// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class lc4 {
    public final double a;
    public final kc4 b = new kc4(9.0d);
    public final kc4 c = new kc4(3.0d);
    public final kc4 d = new kc4(9.0d);

    public lc4(double d) {
        this.a = d;
    }

    public final double a() {
        kc4 kc4Var = this.c;
        return kc4Var.c >= 0.001d ? Math.min(kc4Var.a(), this.b.a()) : this.a;
    }

    public final double b() {
        kc4 kc4Var = this.d;
        if (kc4Var.c >= 0.001d) {
            return kc4Var.a();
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
