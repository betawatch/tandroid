// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class sv2 extends rv2 {
    public double d;
    public double e;
    public double f;
    public double g;

    public final tv2 u(fw2 fw2Var) {
        double d = this.d;
        r(d >= this.e && d <= this.f, Double.valueOf(d));
        tv2 tv2Var = new tv2(s(), this.d, this.e, this.f, this.g, this.a);
        q(fw2Var, tv2Var);
        return tv2Var;
    }

    public final void v(double d) {
        if (d >= 0.0d) {
            this.g = d;
        } else {
            throw new IllegalArgumentException("precision " + d);
        }
    }

    public final void w() {
        this.e = 0.0d;
        this.f = Double.MAX_VALUE;
    }
}
