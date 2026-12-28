// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ch1 extends qc2 {
    public int W;
    public nt0 X;
    public final /* synthetic */ jh1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ch1(jh1 jh1Var, kf9 kf9Var, wie wieVar) {
        super(null, kf9Var, wieVar);
        this.Y = jh1Var;
        this.W = -1;
    }

    @Override // qc2, qe3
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

    @Override // qc2
    public final void W() {
        if (this.W == -1) {
            this.W = this.Y.getNotificationCenter().p(jh1.V0, this.W, false);
        }
        nt0 nt0Var = this.X;
        if (nt0Var != null) {
            nm.r(nt0Var);
            this.X = null;
        }
        if (y21.a) {
            tg4.b("admin logs chatItemAnimator disable notifications");
        }
    }
}
