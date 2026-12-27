// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fc4 {
    public final double a;
    public final ec4 b = new ec4(9.0d);
    public final ec4 c = new ec4(3.0d);
    public final ec4 d = new ec4(9.0d);

    public fc4(double d) {
        this.a = d;
    }

    public final double a() {
        ec4 ec4Var = this.c;
        return ec4Var.c >= 0.001d ? Math.min(ec4Var.a(), this.b.a()) : this.a;
    }

    public final double b() {
        ec4 ec4Var = this.d;
        if (ec4Var.c >= 0.001d) {
            return ec4Var.a();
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
