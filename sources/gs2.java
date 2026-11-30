// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class gs2 extends fs2 {
    public double d;
    public double e;
    public double f;
    public double g;

    public final hs2 u(ts2 ts2Var) {
        double d = this.d;
        r(d >= this.e && d <= this.f, Double.valueOf(d));
        hs2 hs2Var = new hs2(s(), this.d, this.e, this.f, this.g, this.a);
        q(ts2Var, hs2Var);
        return hs2Var;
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
