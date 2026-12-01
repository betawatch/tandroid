// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class bg1 extends cc2 {
    public int W;
    public gs0 X;
    public final /* synthetic */ kg1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bg1(kg1 kg1Var, ub9 ub9Var, atb atbVar) {
        super(null, ub9Var, atbVar);
        this.Y = kg1Var;
        this.W = -1;
    }

    @Override // cc2, fd3
    public final void N() {
        super.N();
        gs0 gs0Var = this.X;
        if (gs0Var != null) {
            gl.r(gs0Var);
        }
        gs0 gs0Var2 = new gs0(this, (byte) 26);
        this.X = gs0Var2;
        gl.d3(gs0Var2);
    }

    @Override // cc2
    public final void V() {
        if (this.W == -1) {
            this.W = this.Y.getNotificationCenter().p(kg1.S0, this.W, false);
        }
        gs0 gs0Var = this.X;
        if (gs0Var != null) {
            gl.r(gs0Var);
            this.X = null;
        }
        if (r11.a) {
            zd4.b("admin logs chatItemAnimator disable notifications");
        }
    }
}
