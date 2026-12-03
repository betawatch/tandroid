// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class m74 {
    public final double a;
    public final l74 b = new l74(9.0d);
    public final l74 c = new l74(3.0d);
    public final l74 d = new l74(9.0d);

    public m74(double d) {
        this.a = d;
    }

    public final double a() {
        l74 l74Var = this.c;
        return l74Var.c >= 0.001d ? Math.min(l74Var.a(), this.b.a()) : this.a;
    }

    public final double b() {
        l74 l74Var = this.d;
        if (l74Var.c >= 0.001d) {
            return l74Var.a();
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
