// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class bu2 extends au2 {
    public double d;
    public double e;
    public double f;
    public double g;

    public final cu2 u(ou2 ou2Var) {
        double d = this.d;
        r(d >= this.e && d <= this.f, Double.valueOf(d));
        cu2 cu2Var = new cu2(s(), this.d, this.e, this.f, this.g, this.a);
        q(ou2Var, cu2Var);
        return cu2Var;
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
