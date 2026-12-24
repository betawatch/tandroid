// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class nc4 {
    public final double a;
    public final mc4 b = new mc4(9.0d);
    public final mc4 c = new mc4(3.0d);
    public final mc4 d = new mc4(9.0d);

    public nc4(double d) {
        this.a = d;
    }

    public final double a() {
        mc4 mc4Var = this.c;
        return mc4Var.c >= 0.001d ? Math.min(mc4Var.a(), this.b.a()) : this.a;
    }

    public final double b() {
        mc4 mc4Var = this.d;
        if (mc4Var.c >= 0.001d) {
            return mc4Var.a();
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
