// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class mu2 extends lu2 {
    public double d;
    public double e;
    public double f;
    public double g;

    public final nu2 u(yu2 yu2Var) {
        double d = this.d;
        r(d >= this.e && d <= this.f, Double.valueOf(d));
        nu2 nu2Var = new nu2(s(), this.d, this.e, this.f, this.g, this.a);
        q(yu2Var, nu2Var);
        return nu2Var;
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
