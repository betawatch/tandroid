// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class pf1 extends jb2 {
    public int W;
    public fv0 X;
    public final /* synthetic */ yf1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pf1(yf1 yf1Var, ra9 ra9Var, trb trbVar) {
        super(null, ra9Var, trbVar);
        this.Y = yf1Var;
        this.W = -1;
    }

    @Override // jb2, lc3
    public final void N() {
        super.N();
        fv0 fv0Var = this.X;
        if (fv0Var != null) {
            hl.r(fv0Var);
        }
        fv0 fv0Var2 = new fv0(this, (byte) 24);
        this.X = fv0Var2;
        hl.d3(fv0Var2);
    }

    @Override // jb2
    public final void V() {
        if (this.W == -1) {
            this.W = this.Y.getNotificationCenter().p(yf1.S0, this.W, false);
        }
        fv0 fv0Var = this.X;
        if (fv0Var != null) {
            hl.r(fv0Var);
            this.X = null;
        }
        if (g11.a) {
            ed4.b("admin logs chatItemAnimator disable notifications");
        }
    }
}
