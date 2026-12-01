// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class s64 {
    public final double a;
    public final r64 b = new r64(9.0d);
    public final r64 c = new r64(3.0d);
    public final r64 d = new r64(9.0d);

    public s64(double d) {
        this.a = d;
    }

    public final double a() {
        r64 r64Var = this.c;
        return r64Var.c >= 0.001d ? Math.min(r64Var.a(), this.b.a()) : this.a;
    }

    public final double b() {
        r64 r64Var = this.d;
        if (r64Var.c >= 0.001d) {
            return r64Var.a();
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
