// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class n74 {
    public final double a;
    public final m74 b = new m74(9.0d);
    public final m74 c = new m74(3.0d);
    public final m74 d = new m74(9.0d);

    public n74(double d) {
        this.a = d;
    }

    public final double a() {
        m74 m74Var = this.c;
        return m74Var.c >= 0.001d ? Math.min(m74Var.a(), this.b.a()) : this.a;
    }

    public final double b() {
        m74 m74Var = this.d;
        if (m74Var.c >= 0.001d) {
            return m74Var.a();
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
