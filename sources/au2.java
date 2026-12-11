// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class au2 extends zt2 {
    public double d;
    public double e;
    public double f;
    public double g;

    public final bu2 u(nu2 nu2Var) {
        double d = this.d;
        r(d >= this.e && d <= this.f, Double.valueOf(d));
        bu2 bu2Var = new bu2(s(), this.d, this.e, this.f, this.g, this.a);
        q(nu2Var, bu2Var);
        return bu2Var;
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
