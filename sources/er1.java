// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class er1 extends oa2 {
    public Runnable W;
    public final /* synthetic */ ku1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public er1(ku1 ku1Var, ku1 ku1Var2, a89 a89Var, ave aveVar) {
        super(ku1Var2, a89Var, aveVar);
        this.X = ku1Var;
    }

    @Override // wb3
    public final void F() {
        ku1 ku1Var = this.X;
        if (ku1Var.qa == -1) {
            ku1Var.qa = ku1Var.getNotificationCenter().p(ku1.ee, ku1Var.qa, false);
        }
    }

    @Override // oa2, wb3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            pm.r(runnable);
            this.W = null;
        }
        dr1 dr1Var = new dr1(this, (byte) 0);
        this.W = dr1Var;
        pm.h3(dr1Var);
    }

    @Override // oa2
    public final void W() {
        ku1 ku1Var = this.X;
        ku1Var.qa = ku1Var.getNotificationCenter().p(ku1.ee, ku1Var.qa, false);
        Runnable runnable = this.W;
        if (runnable != null) {
            pm.r(runnable);
            this.W = null;
        }
        if (i21.a) {
            xc4.b("chatItemAnimator disable notifications");
        }
        o1 o1Var = ku1Var.e0.getAdjustPanLayoutHelper().h;
        pm.r(o1Var);
        o1Var.run();
        sw1 sw1Var = ku1Var.e0.P4;
        pm.r(sw1Var);
        sw1Var.run();
    }

    @Override // oa2, wb3, i89
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            pm.r(runnable);
        }
        dr1 dr1Var = new dr1(this, (byte) 1);
        this.W = dr1Var;
        pm.h3(dr1Var);
    }
}
