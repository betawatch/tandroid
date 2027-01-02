// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class nr2 extends mr2 {
    public double d;
    public double e;
    public double f;
    public double g;

    public final or2 u(qg2 qg2Var) {
        double d = this.d;
        r(d >= this.e && d <= this.f, Double.valueOf(d));
        or2 or2Var = new or2(s(), this.d, this.e, this.f, this.g, this.a);
        q(qg2Var, or2Var);
        return or2Var;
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
