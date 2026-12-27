// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class nw2 extends mw2 {
    public double d;
    public double e;
    public double f;
    public double g;

    public final ow2 u(ax2 ax2Var) {
        double d = this.d;
        r(d >= this.e && d <= this.f, Double.valueOf(d));
        ow2 ow2Var = new ow2(s(), this.d, this.e, this.f, this.g, this.a);
        q(ax2Var, ow2Var);
        return ow2Var;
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
