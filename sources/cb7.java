// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class cb7 extends pc2 {
    public Runnable W;

    @Override // pc2, yd3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            pl.r(runnable);
            this.W = null;
        }
        bb7 bb7Var = new bb7(this, (byte) 0);
        this.W = bb7Var;
        pl.e3(bb7Var);
    }

    @Override // pc2
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            pl.r(runnable);
            this.W = null;
        }
        if (e21.a) {
            ef4.b("chatItemAnimator disable notifications");
        }
    }

    @Override // pc2, yd3, de9
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            pl.r(runnable);
        }
        bb7 bb7Var = new bb7(this, (byte) 1);
        this.W = bb7Var;
        pl.e3(bb7Var);
    }

    @Override // yd3
    public final void F() {
    }
}
