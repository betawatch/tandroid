// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class og1 extends jb2 {
    public int W;
    public ct0 X;
    public final /* synthetic */ vg1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public og1(vg1 vg1Var, rb9 rb9Var, wue wueVar) {
        super(null, rb9Var, wueVar);
        this.Y = vg1Var;
        this.W = -1;
    }

    @Override // jb2, ad3
    public final void N() {
        super.N();
        ct0 ct0Var = this.X;
        if (ct0Var != null) {
            pm.r(ct0Var);
        }
        ct0 ct0Var2 = new ct0(this, (byte) 27);
        this.X = ct0Var2;
        pm.h3(ct0Var2);
    }

    @Override // jb2
    public final void W() {
        if (this.W == -1) {
            this.W = this.Y.getNotificationCenter().p(vg1.V0, this.W, false);
        }
        ct0 ct0Var = this.X;
        if (ct0Var != null) {
            pm.r(ct0Var);
            this.X = null;
        }
        if (n21.a) {
            qe4.b("admin logs chatItemAnimator disable notifications");
        }
    }
}
