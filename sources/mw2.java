// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class mw2 extends lw2 {
    public double d;
    public double e;
    public double f;
    public double g;

    public final nw2 u(zw2 zw2Var) {
        double d = this.d;
        r(d >= this.e && d <= this.f, Double.valueOf(d));
        nw2 nw2Var = new nw2(s(), this.d, this.e, this.f, this.g, this.a);
        q(zw2Var, nw2Var);
        return nw2Var;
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
