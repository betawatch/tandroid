// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class pg1 extends qc2 {
    public int W;
    public ts0 X;
    public final /* synthetic */ yg1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pg1(yg1 yg1Var, mc9 mc9Var, stb stbVar) {
        super(null, mc9Var, stbVar);
        this.Y = yg1Var;
        this.W = -1;
    }

    @Override // qc2, zd3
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

    @Override // qc2
    public final void V() {
        if (this.W == -1) {
            this.W = this.Y.getNotificationCenter().p(yg1.S0, this.W, false);
        }
        ts0 ts0Var = this.X;
        if (ts0Var != null) {
            pl.r(ts0Var);
            this.X = null;
        }
        if (e21.a) {
            ve4.b("admin logs chatItemAnimator disable notifications");
        }
    }
}
