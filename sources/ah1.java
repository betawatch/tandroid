// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ah1 extends cd2 {
    public int W;
    public ct0 X;
    public final /* synthetic */ ih1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ah1(ih1 ih1Var, dg9 dg9Var, yxb yxbVar) {
        super(null, dg9Var, yxbVar);
        this.Y = ih1Var;
        this.W = -1;
    }

    @Override // cd2, ve3
    public final void N() {
        super.N();
        ct0 ct0Var = this.X;
        if (ct0Var != null) {
            bm.r(ct0Var);
        }
        ct0 ct0Var2 = new ct0(this, (byte) 26);
        this.X = ct0Var2;
        bm.f3(ct0Var2);
    }

    @Override // cd2
    public final void V() {
        if (this.W == -1) {
            this.W = this.Y.getNotificationCenter().p(ih1.S0, this.W, false);
        }
        ct0 ct0Var = this.X;
        if (ct0Var != null) {
            bm.r(ct0Var);
            this.X = null;
        }
        if (o21.a) {
            bg4.b("admin logs chatItemAnimator disable notifications");
        }
    }
}
