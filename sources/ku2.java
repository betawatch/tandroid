// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class ku2 extends ju2 {
    public double d;
    public double e;
    public double f;
    public double g;

    public final lu2 u(wu2 wu2Var) {
        double d = this.d;
        r(d >= this.e && d <= this.f, Double.valueOf(d));
        lu2 lu2Var = new lu2(s(), this.d, this.e, this.f, this.g, this.a);
        q(wu2Var, lu2Var);
        return lu2Var;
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
