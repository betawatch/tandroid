// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class lr1 extends cc2 {
    public Runnable W;
    public final /* synthetic */ ov1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lr1(ov1 ov1Var, ov1 ov1Var2, jr1 jr1Var, atb atbVar) {
        super(ov1Var2, jr1Var, atbVar);
        this.X = ov1Var;
    }

    @Override // fd3
    public final void F() {
        ov1 ov1Var = this.X;
        if (ov1Var.ga == -1) {
            ov1Var.ga = ov1Var.getNotificationCenter().p(ov1.Kd, ov1Var.ga, false);
        }
    }

    @Override // cc2, fd3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            gl.r(runnable);
            this.W = null;
        }
        kr1 kr1Var = new kr1(this, (byte) 1);
        this.W = kr1Var;
        gl.d3(kr1Var);
    }

    @Override // cc2
    public final void V() {
        ov1 ov1Var = this.X;
        ov1Var.ga = ov1Var.getNotificationCenter().p(ov1.Kd, ov1Var.ga, false);
        Runnable runnable = this.W;
        if (runnable != null) {
            gl.r(runnable);
            this.W = null;
        }
        if (r11.a) {
            zd4.b("chatItemAnimator disable notifications");
        }
        p1 p1Var = ov1Var.a0.getAdjustPanLayoutHelper().h;
        gl.r(p1Var);
        p1Var.run();
        sx1 sx1Var = ov1Var.a0.M4;
        gl.r(sx1Var);
        sx1Var.run();
    }

    @Override // cc2, fd3, hc9
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            gl.r(runnable);
        }
        kr1 kr1Var = new kr1(this, (byte) 0);
        this.W = kr1Var;
        gl.d3(kr1Var);
    }
}
