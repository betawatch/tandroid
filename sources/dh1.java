// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class dh1 extends rc2 {
    public int W;
    public nt0 X;
    public final /* synthetic */ kh1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dh1(kh1 kh1Var, ch9 ch9Var, ule uleVar) {
        super(null, ch9Var, uleVar);
        this.Y = kh1Var;
        this.W = -1;
    }

    @Override // rc2, re3
    public final void N() {
        super.N();
        nt0 nt0Var = this.X;
        if (nt0Var != null) {
            nm.r(nt0Var);
        }
        nt0 nt0Var2 = new nt0(this, (byte) 27);
        this.X = nt0Var2;
        nm.h3(nt0Var2);
    }

    @Override // rc2
    public final void W() {
        if (this.W == -1) {
            this.W = this.Y.getNotificationCenter().p(kh1.V0, this.W, false);
        }
        nt0 nt0Var = this.X;
        if (nt0Var != null) {
            nm.r(nt0Var);
            this.X = null;
        }
        if (z21.a) {
            ug4.b("admin logs chatItemAnimator disable notifications");
        }
    }
}
