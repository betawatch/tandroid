// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class hs1 extends xc2 {
    public Runnable W;
    public final /* synthetic */ hw1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs1(hw1 hw1Var, hw1 hw1Var2, fs1 fs1Var, ewb ewbVar) {
        super(hw1Var2, fs1Var, ewbVar);
        this.X = hw1Var;
    }

    @Override // he3
    public final void F() {
        hw1 hw1Var = this.X;
        if (hw1Var.ka == -1) {
            hw1Var.ka = hw1Var.getNotificationCenter().p(hw1.Wd, hw1Var.ka, false);
        }
    }

    @Override // xc2, he3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            am.r(runnable);
            this.W = null;
        }
        gs1 gs1Var = new gs1(this, (byte) 1);
        this.W = gs1Var;
        am.f3(gs1Var);
    }

    @Override // xc2
    public final void V() {
        hw1 hw1Var = this.X;
        hw1Var.ka = hw1Var.getNotificationCenter().p(hw1.Wd, hw1Var.ka, false);
        Runnable runnable = this.W;
        if (runnable != null) {
            am.r(runnable);
            this.W = null;
        }
        if (o21.a) {
            lf4.b("chatItemAnimator disable notifications");
        }
        p1 p1Var = hw1Var.a0.getAdjustPanLayoutHelper().h;
        am.r(p1Var);
        p1Var.run();
        ly1 ly1Var = hw1Var.a0.M4;
        am.r(ly1Var);
        ly1Var.run();
    }

    @Override // xc2, he3, if9
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            am.r(runnable);
        }
        gs1 gs1Var = new gs1(this, (byte) 0);
        this.W = gs1Var;
        am.f3(gs1Var);
    }
}
