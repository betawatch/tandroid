// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class st2 extends rt2 {
    public double d;
    public double e;
    public double f;
    public double g;

    public final tt2 u(fu2 fu2Var) {
        double d = this.d;
        r(d >= this.e && d <= this.f, Double.valueOf(d));
        tt2 tt2Var = new tt2(s(), this.d, this.e, this.f, this.g, this.a);
        q(fu2Var, tt2Var);
        return tt2Var;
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
