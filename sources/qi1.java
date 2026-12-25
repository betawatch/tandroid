// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qi1 extends ff2 {
    public int W;
    public pu0 X;
    public final /* synthetic */ yi1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qi1(yi1 yi1Var, un9 un9Var, z6c z6cVar) {
        super(null, un9Var, z6cVar);
        this.Y = yi1Var;
        this.W = -1;
    }

    @Override // ff2, rh3
    public final void N() {
        super.N();
        pu0 pu0Var = this.X;
        if (pu0Var != null) {
            cn.r(pu0Var);
        }
        pu0 pu0Var2 = new pu0(this, (byte) 27);
        this.X = pu0Var2;
        cn.g3(pu0Var2);
    }

    @Override // ff2
    public final void W() {
        if (this.W == -1) {
            this.W = this.Y.getNotificationCenter().p(yi1.V0, this.W, false);
        }
        pu0 pu0Var = this.X;
        if (pu0Var != null) {
            cn.r(pu0Var);
            this.X = null;
        }
        if (e41.a) {
            rk4.b("admin logs chatItemAnimator disable notifications");
        }
    }
}
