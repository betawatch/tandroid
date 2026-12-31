// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class js2 extends is2 {
    public double d;
    public double e;
    public double f;
    public double g;

    public final ks2 u(oh2 oh2Var) {
        double d = this.d;
        r(d >= this.e && d <= this.f, Double.valueOf(d));
        ks2 ks2Var = new ks2(s(), this.d, this.e, this.f, this.g, this.a);
        q(oh2Var, ks2Var);
        return ks2Var;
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
