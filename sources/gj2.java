// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class gj2 implements tqa {
    public final /* synthetic */ ej2 a;
    public final /* synthetic */ ij2 b;

    public gj2(ij2 ij2Var, ej2 ej2Var) {
        this.b = ij2Var;
        this.a = ej2Var;
    }

    @Override // tqa
    public final void l(int i) {
        ij2 ij2Var = this.b;
        ij2Var.t1 = i;
        ij2Var.F0(true);
    }

    @Override // tqa
    public final void o() {
        int measuredHeight = this.b.n1.getMeasuredHeight();
        ej2 ej2Var = this.a;
        ej2Var.z(0 - ej2Var.getScrollX(), measuredHeight - ej2Var.getScrollY(), false);
    }
}
