// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class si1 extends gf2 {
    public int W;
    public qu0 X;
    public final /* synthetic */ aj1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si1(aj1 aj1Var, uo9 uo9Var, h8c h8cVar) {
        super(null, uo9Var, h8cVar);
        this.Y = aj1Var;
        this.W = -1;
    }

    @Override // gf2, th3
    public final void N() {
        super.N();
        qu0 qu0Var = this.X;
        if (qu0Var != null) {
            cn.r(qu0Var);
        }
        qu0 qu0Var2 = new qu0(this, (byte) 27);
        this.X = qu0Var2;
        cn.g3(qu0Var2);
    }

    @Override // gf2
    public final void W() {
        if (this.W == -1) {
            this.W = this.Y.getNotificationCenter().p(aj1.V0, this.W, false);
        }
        qu0 qu0Var = this.X;
        if (qu0Var != null) {
            cn.r(qu0Var);
            this.X = null;
        }
        if (g41.a) {
            tk4.b("admin logs chatItemAnimator disable notifications");
        }
    }
}
