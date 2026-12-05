// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fh2 extends yd3 {
    public final co F = new co((int[]) null);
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
    public final void P(ue9 ue9Var) {
        this.G.c.invalidate();
    }

    @Override // yd3, de9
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
