// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ug1 extends uc2 {
    public int W;
    public ys0 X;
    public final /* synthetic */ dh1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ug1(dh1 dh1Var, ce9 ce9Var, nvb nvbVar) {
        super(null, ce9Var, nvbVar);
        this.Y = dh1Var;
        this.W = -1;
    }

    @Override // uc2, ee3
    public final void N() {
        super.N();
        ys0 ys0Var = this.X;
        if (ys0Var != null) {
            ul.r(ys0Var);
        }
        ys0 ys0Var2 = new ys0(this, (byte) 26);
        this.X = ys0Var2;
        ul.e3(ys0Var2);
    }

    @Override // uc2
    public final void V() {
        if (this.W == -1) {
            this.W = this.Y.getNotificationCenter().p(dh1.S0, this.W, false);
        }
        ys0 ys0Var = this.X;
        if (ys0Var != null) {
            ul.r(ys0Var);
            this.X = null;
        }
        if (j21.a) {
            if4.b("admin logs chatItemAnimator disable notifications");
        }
    }
}
