// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ck2 extends rh3 {
    public final rp F = new rp((int[]) null);
    public final /* synthetic */ ok2 G;

    public ck2(ok2 ok2Var) {
        this.G = ok2Var;
    }

    @Override // rh3
    public final void N() {
        this.F.e();
    }

    @Override // rh3
    public final void O() {
        this.G.c.invalidate();
    }

    @Override // rh3
    public final void P(vo9 vo9Var) {
        this.G.c.invalidate();
    }

    @Override // rh3, eo9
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
