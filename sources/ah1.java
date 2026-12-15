// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ah1 extends cd2 {
    public int W;
    public ct0 X;
    public final /* synthetic */ ih1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ah1(ih1 ih1Var, gg9 gg9Var, cyb cybVar) {
        super(null, gg9Var, cybVar);
        this.Y = ih1Var;
        this.W = -1;
    }

    @Override // cd2, ve3
    public final void N() {
        super.N();
        ct0 ct0Var = this.X;
        if (ct0Var != null) {
            bm.r(ct0Var);
        }
        ct0 ct0Var2 = new ct0(this, (byte) 26);
        this.X = ct0Var2;
        bm.f3(ct0Var2);
    }

    @Override // cd2
    public final void V() {
        if (this.W == -1) {
            this.W = this.Y.getNotificationCenter().p(ih1.S0, this.W, false);
        }
        ct0 ct0Var = this.X;
        if (ct0Var != null) {
            bm.r(ct0Var);
            this.X = null;
        }
        if (o21.a) {
            cg4.b("admin logs chatItemAnimator disable notifications");
        }
    }
}
