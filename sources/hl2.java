// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hl2 implements lwa {
    public final /* synthetic */ fl2 a;
    public final /* synthetic */ jl2 b;

    public hl2(jl2 jl2Var, fl2 fl2Var) {
        this.b = jl2Var;
        this.a = fl2Var;
    }

    @Override // lwa
    public final void k(int i) {
        jl2 jl2Var = this.b;
        jl2Var.p1 = i;
        jl2Var.z0(true);
    }

    @Override // lwa
    public final void p() {
        int measuredHeight = this.b.j1.getMeasuredHeight();
        fl2 fl2Var = this.a;
        fl2Var.z(0 - fl2Var.getScrollX(), measuredHeight - fl2Var.getScrollY(), false);
    }
}
