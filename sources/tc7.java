// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class tc7 extends qc2 {
    public Runnable W;

    @Override // qc2, qe3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            nm.r(runnable);
            this.W = null;
        }
        sc7 sc7Var = new sc7(this, (byte) 0);
        this.W = sc7Var;
        nm.h3(sc7Var);
    }

    @Override // qc2
    public final void W() {
        Runnable runnable = this.W;
        if (runnable != null) {
            nm.r(runnable);
            this.W = null;
        }
        if (y21.a) {
            tg4.b("chatItemAnimator disable notifications");
        }
    }

    @Override // qc2, qe3, tf9
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            nm.r(runnable);
        }
        sc7 sc7Var = new sc7(this, (byte) 1);
        this.W = sc7Var;
        nm.h3(sc7Var);
    }

    @Override // qe3
    public final void F() {
    }
}
