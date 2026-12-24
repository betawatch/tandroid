// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class hl2 implements qya {
    public final /* synthetic */ fl2 a;
    public final /* synthetic */ jl2 b;

    public hl2(jl2 jl2Var, fl2 fl2Var) {
        this.b = jl2Var;
        this.a = fl2Var;
    }

    @Override // qya
    public final void l(int i) {
        jl2 jl2Var = this.b;
        jl2Var.p1 = i;
        jl2Var.A0(true);
    }

    @Override // qya
    public final void p() {
        int measuredHeight = this.b.j1.getMeasuredHeight();
        fl2 fl2Var = this.a;
        fl2Var.z(0 - fl2Var.getScrollX(), measuredHeight - fl2Var.getScrollY(), false);
    }
}
