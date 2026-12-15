// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class hl2 implements pwa {
    public final /* synthetic */ fl2 a;
    public final /* synthetic */ jl2 b;

    public hl2(jl2 jl2Var, fl2 fl2Var) {
        this.b = jl2Var;
        this.a = fl2Var;
    }

    @Override // pwa
    public final void k(int i) {
        jl2 jl2Var = this.b;
        jl2Var.p1 = i;
        jl2Var.z0(true);
    }

    @Override // pwa
    public final void p() {
        int measuredHeight = this.b.j1.getMeasuredHeight();
        fl2 fl2Var = this.a;
        fl2Var.z(0 - fl2Var.getScrollX(), measuredHeight - fl2Var.getScrollY(), false);
    }
}
