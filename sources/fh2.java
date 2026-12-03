// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class fh2 extends yd3 {
    public final bo F = new bo((int[]) null);
    public final /* synthetic */ rh2 G;

    public fh2(rh2 rh2Var) {
        this.G = rh2Var;
    }

    @Override // yd3
    public final void N() {
        this.F.e();
    }

    @Override // yd3
    public final void O() {
        this.G.c.invalidate();
    }

    @Override // yd3
    public final void P(od9 od9Var) {
        this.G.c.invalidate();
    }

    @Override // yd3, wc9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            this.F.d();
        }
        super.m();
    }
}
