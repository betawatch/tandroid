// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class mk2 implements qsa {
    public final /* synthetic */ kk2 a;
    public final /* synthetic */ ok2 b;

    public mk2(ok2 ok2Var, kk2 kk2Var) {
        this.b = ok2Var;
        this.a = kk2Var;
    }

    @Override // qsa
    public final void k(int i) {
        ok2 ok2Var = this.b;
        ok2Var.p1 = i;
        ok2Var.z0(true);
    }

    @Override // qsa
    public final void p() {
        int measuredHeight = this.b.j1.getMeasuredHeight();
        kk2 kk2Var = this.a;
        kk2Var.z(0 - kk2Var.getScrollX(), measuredHeight - kk2Var.getScrollY(), false);
    }
}
