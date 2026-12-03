// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class og1 extends pc2 {
    public int W;
    public ss0 X;
    public final /* synthetic */ xg1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public og1(xg1 xg1Var, lc9 lc9Var, rtb rtbVar) {
        super(null, lc9Var, rtbVar);
        this.Y = xg1Var;
        this.W = -1;
    }

    @Override // pc2, yd3
    public final void N() {
        super.N();
        ss0 ss0Var = this.X;
        if (ss0Var != null) {
            ol.r(ss0Var);
        }
        ss0 ss0Var2 = new ss0(this, (byte) 26);
        this.X = ss0Var2;
        ol.d3(ss0Var2);
    }

    @Override // pc2
    public final void V() {
        if (this.W == -1) {
            this.W = this.Y.getNotificationCenter().p(xg1.S0, this.W, false);
        }
        ss0 ss0Var = this.X;
        if (ss0Var != null) {
            ol.r(ss0Var);
            this.X = null;
        }
        if (d21.a) {
            ue4.b("admin logs chatItemAnimator disable notifications");
        }
    }
}
