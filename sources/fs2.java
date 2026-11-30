// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class fs2 extends es2 {
    public double d;
    public double e;
    public double f;
    public double g;

    public final gs2 u(ss2 ss2Var) {
        double d = this.d;
        r(d >= this.e && d <= this.f, Double.valueOf(d));
        gs2 gs2Var = new gs2(s(), this.d, this.e, this.f, this.g, this.a);
        q(ss2Var, gs2Var);
        return gs2Var;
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
