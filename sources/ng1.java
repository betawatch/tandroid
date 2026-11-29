// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ng1 extends fc2 {
    public int W;
    public vs0 X;
    public final /* synthetic */ wg1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ng1(wg1 wg1Var, u99 u99Var, wqb wqbVar) {
        super(null, u99Var, wqbVar);
        this.Y = wg1Var;
        this.W = -1;
    }

    @Override // fc2, hd3
    public final void N() {
        super.N();
        vs0 vs0Var = this.X;
        if (vs0Var != null) {
            hm.r(vs0Var);
        }
        vs0 vs0Var2 = new vs0(this, (byte) 26);
        this.X = vs0Var2;
        hm.c3(vs0Var2);
    }

    @Override // fc2
    public final void V() {
        if (this.W == -1) {
            this.W = this.Y.getNotificationCenter().p(wg1.S0, this.W, false);
        }
        vs0 vs0Var = this.X;
        if (vs0Var != null) {
            hm.r(vs0Var);
            this.X = null;
        }
        if (f21.a) {
            fd4.b("admin logs chatItemAnimator disable notifications");
        }
    }
}
