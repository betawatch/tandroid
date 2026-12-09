// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class js1 extends zc2 {
    public Runnable W;
    public final /* synthetic */ kw1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js1(kw1 kw1Var, kw1 kw1Var2, hs1 hs1Var, iwb iwbVar) {
        super(kw1Var2, hs1Var, iwbVar);
        this.X = kw1Var;
    }

    @Override // je3
    public final void F() {
        kw1 kw1Var = this.X;
        if (kw1Var.ga == -1) {
            kw1Var.ga = kw1Var.getNotificationCenter().p(kw1.Sd, kw1Var.ga, false);
        }
    }

    @Override // zc2, je3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
            this.W = null;
        }
        is1 is1Var = new is1(this, (byte) 1);
        this.W = is1Var;
        bm.f3(is1Var);
    }

    @Override // zc2
    public final void V() {
        kw1 kw1Var = this.X;
        kw1Var.ga = kw1Var.getNotificationCenter().p(kw1.Sd, kw1Var.ga, false);
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
            this.W = null;
        }
        if (o21.a) {
            mf4.b("chatItemAnimator disable notifications");
        }
        p1 p1Var = kw1Var.a0.getAdjustPanLayoutHelper().h;
        bm.r(p1Var);
        p1Var.run();
        py1 py1Var = kw1Var.a0.M4;
        bm.r(py1Var);
        py1Var.run();
    }

    @Override // zc2, je3, rf9
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
        }
        is1 is1Var = new is1(this, (byte) 0);
        this.W = is1Var;
        bm.f3(is1Var);
    }
}
