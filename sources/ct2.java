// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class ct2 extends bt2 {
    public double d;
    public double e;
    public double f;
    public double g;

    public final dt2 u(pt2 pt2Var) {
        double d = this.d;
        r(d >= this.e && d <= this.f, Double.valueOf(d));
        dt2 dt2Var = new dt2(s(), this.d, this.e, this.f, this.g, this.a);
        q(pt2Var, dt2Var);
        return dt2Var;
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
