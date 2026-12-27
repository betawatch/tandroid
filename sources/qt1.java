// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qt1 extends xe2 {
    public Runnable W;
    public final /* synthetic */ qx1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qt1(qx1 qx1Var, qx1 qx1Var2, ot1 ot1Var, bqd bqdVar) {
        super(qx1Var2, ot1Var, bqdVar);
        this.X = qx1Var;
    }

    @Override // kh3
    public final void F() {
        qx1 qx1Var = this.X;
        if (qx1Var.qa == -1) {
            qx1Var.qa = qx1Var.getNotificationCenter().p(qx1.ee, qx1Var.qa, false);
        }
    }

    @Override // xe2, kh3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            an.r(runnable);
            this.W = null;
        }
        pt1 pt1Var = new pt1(this, (byte) 0);
        this.W = pt1Var;
        an.h3(pt1Var);
    }

    @Override // xe2
    public final void W() {
        qx1 qx1Var = this.X;
        qx1Var.qa = qx1Var.getNotificationCenter().p(qx1.ee, qx1Var.qa, false);
        Runnable runnable = this.W;
        if (runnable != null) {
            an.r(runnable);
            this.W = null;
        }
        if (z31.a) {
            lk4.b("chatItemAnimator disable notifications");
        }
        o1 o1Var = qx1Var.e0.getAdjustPanLayoutHelper().h;
        an.r(o1Var);
        o1Var.run();
        yz1 yz1Var = qx1Var.e0.P4;
        an.r(yz1Var);
        yz1Var.run();
    }

    @Override // xe2, kh3, zn9
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            an.r(runnable);
        }
        pt1 pt1Var = new pt1(this, (byte) 1);
        this.W = pt1Var;
        an.h3(pt1Var);
    }
}
