// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class lr1 extends jb2 {
    public Runnable W;
    public final /* synthetic */ wu1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lr1(wu1 wu1Var, wu1 wu1Var2, jr1 jr1Var, wue wueVar) {
        super(wu1Var2, jr1Var, wueVar);
        this.X = wu1Var;
    }

    @Override // ad3
    public final void F() {
        wu1 wu1Var = this.X;
        if (wu1Var.qa == -1) {
            wu1Var.qa = wu1Var.getNotificationCenter().p(wu1.ee, wu1Var.qa, false);
        }
    }

    @Override // jb2, ad3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            pm.r(runnable);
            this.W = null;
        }
        kr1 kr1Var = new kr1(this, (byte) 0);
        this.W = kr1Var;
        pm.h3(kr1Var);
    }

    @Override // jb2
    public final void W() {
        wu1 wu1Var = this.X;
        wu1Var.qa = wu1Var.getNotificationCenter().p(wu1.ee, wu1Var.qa, false);
        Runnable runnable = this.W;
        if (runnable != null) {
            pm.r(runnable);
            this.W = null;
        }
        if (n21.a) {
            qe4.b("chatItemAnimator disable notifications");
        }
        o1 o1Var = wu1Var.e0.getAdjustPanLayoutHelper().h;
        pm.r(o1Var);
        o1Var.run();
        ex1 ex1Var = wu1Var.e0.P4;
        pm.r(ex1Var);
        ex1Var.run();
    }

    @Override // jb2, ad3, ac9
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            pm.r(runnable);
        }
        kr1 kr1Var = new kr1(this, (byte) 1);
        this.W = kr1Var;
        pm.h3(kr1Var);
    }
}
