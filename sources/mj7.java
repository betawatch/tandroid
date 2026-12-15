// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class mj7 implements gi3 {
    public final /* synthetic */ pj7 a;

    public mj7(pj7 pj7Var) {
        this.a = pj7Var;
    }

    @Override // gi3
    public final void k(ki3 ki3Var) {
        pj7 pj7Var = this.a;
        gw1 gw1Var = pj7Var.f;
        if (lj7.s1(pj7Var.r).O1().J(ki3Var.getDialogId())) {
            gw1Var.getOrCreateStoryViewer().getClass();
            gw1Var.getOrCreateStoryViewer().H(pj7Var.c, ki3Var.getDialogId(), jgb.a((dg9) ki3Var.getParent()));
        }
    }

    @Override // gi3
    public final boolean l() {
        return false;
    }

    @Override // gi3
    public final void o(ki3 ki3Var) {
    }

    @Override // gi3
    public final void r() {
    }

    @Override // gi3
    public final void v(ki3 ki3Var) {
    }

    @Override // gi3
    public final void w(ki3 ki3Var) {
    }
}
