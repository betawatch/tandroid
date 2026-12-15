// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class hl2 implements rwa {
    public final /* synthetic */ fl2 a;
    public final /* synthetic */ jl2 b;

    public hl2(jl2 jl2Var, fl2 fl2Var) {
        this.b = jl2Var;
        this.a = fl2Var;
    }

    @Override // rwa
    public final void k(int i) {
        jl2 jl2Var = this.b;
        jl2Var.p1 = i;
        jl2Var.z0(true);
    }

    @Override // rwa
    public final void p() {
        int measuredHeight = this.b.j1.getMeasuredHeight();
        fl2 fl2Var = this.a;
        fl2Var.z(0 - fl2Var.getScrollX(), measuredHeight - fl2Var.getScrollY(), false);
    }
}
