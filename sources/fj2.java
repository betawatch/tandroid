// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class fj2 implements lpa {
    public final /* synthetic */ dj2 a;
    public final /* synthetic */ hj2 b;

    public fj2(hj2 hj2Var, dj2 dj2Var) {
        this.b = hj2Var;
        this.a = dj2Var;
    }

    @Override // lpa
    public final void l(int i) {
        hj2 hj2Var = this.b;
        hj2Var.t1 = i;
        hj2Var.F0(true);
    }

    @Override // lpa
    public final void n() {
        int measuredHeight = this.b.n1.getMeasuredHeight();
        dj2 dj2Var = this.a;
        dj2Var.z(0 - dj2Var.getScrollX(), measuredHeight - dj2Var.getScrollY(), false);
    }
}
