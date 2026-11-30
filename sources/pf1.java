// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class pf1 extends ib2 {
    public int W;
    public fv0 X;
    public final /* synthetic */ yf1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pf1(yf1 yf1Var, l99 l99Var, kqb kqbVar) {
        super(null, l99Var, kqbVar);
        this.Y = yf1Var;
        this.W = -1;
    }

    @Override // ib2, ic3
    public final void N() {
        super.N();
        fv0 fv0Var = this.X;
        if (fv0Var != null) {
            gl.r(fv0Var);
        }
        fv0 fv0Var2 = new fv0(this, (byte) 24);
        this.X = fv0Var2;
        gl.d3(fv0Var2);
    }

    @Override // ib2
    public final void V() {
        if (this.W == -1) {
            this.W = this.Y.getNotificationCenter().p(yf1.S0, this.W, false);
        }
        fv0 fv0Var = this.X;
        if (fv0Var != null) {
            gl.r(fv0Var);
            this.X = null;
        }
        if (g11.a) {
            yc4.b("admin logs chatItemAnimator disable notifications");
        }
    }
}
