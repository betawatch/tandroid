// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class tw2 extends sw2 {
    public double d;
    public double e;
    public double f;
    public double g;

    public final uw2 u(gx2 gx2Var) {
        double d = this.d;
        r(d >= this.e && d <= this.f, Double.valueOf(d));
        uw2 uw2Var = new uw2(s(), this.d, this.e, this.f, this.g, this.a);
        q(gx2Var, uw2Var);
        return uw2Var;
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
