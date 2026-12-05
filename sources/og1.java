// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class og1 extends pc2 {
    public int W;
    public ts0 X;
    public final /* synthetic */ xg1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public og1(xg1 xg1Var, td9 td9Var, hvb hvbVar) {
        super(null, td9Var, hvbVar);
        this.Y = xg1Var;
        this.W = -1;
    }

    @Override // pc2, yd3
    public final void N() {
        super.N();
        ts0 ts0Var = this.X;
        if (ts0Var != null) {
            pl.r(ts0Var);
        }
        ts0 ts0Var2 = new ts0(this, (byte) 26);
        this.X = ts0Var2;
        pl.e3(ts0Var2);
    }

    @Override // pc2
    public final void V() {
        if (this.W == -1) {
            this.W = this.Y.getNotificationCenter().p(xg1.S0, this.W, false);
        }
        ts0 ts0Var = this.X;
        if (ts0Var != null) {
            pl.r(ts0Var);
            this.X = null;
        }
        if (e21.a) {
            ef4.b("admin logs chatItemAnimator disable notifications");
        }
    }
}
