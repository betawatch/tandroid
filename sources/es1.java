// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class es1 extends qc2 {
    public Runnable W;
    public final /* synthetic */ yv1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public es1(yv1 yv1Var, yv1 yv1Var2, cs1 cs1Var, wie wieVar) {
        super(yv1Var2, cs1Var, wieVar);
        this.X = yv1Var;
    }

    @Override // qe3
    public final void F() {
        yv1 yv1Var = this.X;
        if (yv1Var.qa == -1) {
            yv1Var.qa = yv1Var.getNotificationCenter().p(yv1.ee, yv1Var.qa, false);
        }
    }

    @Override // qc2, qe3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            nm.r(runnable);
            this.W = null;
        }
        ds1 ds1Var = new ds1(this, (byte) 0);
        this.W = ds1Var;
        nm.h3(ds1Var);
    }

    @Override // qc2
    public final void W() {
        yv1 yv1Var = this.X;
        yv1Var.qa = yv1Var.getNotificationCenter().p(yv1.ee, yv1Var.qa, false);
        Runnable runnable = this.W;
        if (runnable != null) {
            nm.r(runnable);
            this.W = null;
        }
        if (y21.a) {
            tg4.b("chatItemAnimator disable notifications");
        }
        o1 o1Var = yv1Var.e0.getAdjustPanLayoutHelper().h;
        nm.r(o1Var);
        o1Var.run();
        ey1 ey1Var = yv1Var.e0.P4;
        nm.r(ey1Var);
        ey1Var.run();
    }

    @Override // qc2, qe3, tf9
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            nm.r(runnable);
        }
        ds1 ds1Var = new ds1(this, (byte) 1);
        this.W = ds1Var;
        nm.h3(ds1Var);
    }
}
