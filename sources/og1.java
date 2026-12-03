// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class og1 extends pc2 {
    public int W;
    public ss0 X;
    public final /* synthetic */ xg1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public og1(xg1 xg1Var, mc9 mc9Var, stb stbVar) {
        super(null, mc9Var, stbVar);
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
            ve4.b("admin logs chatItemAnimator disable notifications");
        }
    }
}
