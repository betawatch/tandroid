// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ig1 extends oa2 {
    public int W;
    public zs0 X;
    public final /* synthetic */ pg1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ig1(pg1 pg1Var, a89 a89Var, ave aveVar) {
        super(null, a89Var, aveVar);
        this.Y = pg1Var;
        this.W = -1;
    }

    @Override // oa2, wb3
    public final void N() {
        super.N();
        zs0 zs0Var = this.X;
        if (zs0Var != null) {
            pm.r(zs0Var);
        }
        zs0 zs0Var2 = new zs0(this, (byte) 27);
        this.X = zs0Var2;
        pm.h3(zs0Var2);
    }

    @Override // oa2
    public final void W() {
        if (this.W == -1) {
            this.W = this.Y.getNotificationCenter().p(pg1.V0, this.W, false);
        }
        zs0 zs0Var = this.X;
        if (zs0Var != null) {
            pm.r(zs0Var);
            this.X = null;
        }
        if (i21.a) {
            xc4.b("admin logs chatItemAnimator disable notifications");
        }
    }
}
