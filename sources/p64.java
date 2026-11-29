// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class p64 {
    public final double a;
    public final o64 b = new o64(9.0d);
    public final o64 c = new o64(3.0d);
    public final o64 d = new o64(9.0d);

    public p64(double d) {
        this.a = d;
    }

    public final double a() {
        o64 o64Var = this.c;
        return o64Var.c >= 0.001d ? Math.min(o64Var.a(), this.b.a()) : this.a;
    }

    public final double b() {
        o64 o64Var = this.d;
        if (o64Var.c >= 0.001d) {
            return o64Var.a();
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
