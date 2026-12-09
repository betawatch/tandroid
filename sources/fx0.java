// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fx0 implements y32, py4, vd {
    public final /* synthetic */ fy0 a;

    public /* synthetic */ fx0(fy0 fy0Var) {
        this.a = fy0Var;
    }

    @Override // y32
    public final void e(boolean z) {
        fy0 fy0Var = this.a;
        if (fy0Var.f0 && z) {
            return;
        }
        fy0Var.m(true);
    }

    @Override // py4
    public final Object h(Object obj) {
        return Boolean.valueOf(this.a.f.getKeyboardHeight() >= bm.M(20.0f));
    }

    @Override // vd
    public final void m(de deVar, int i) {
        this.a.m(false);
    }
}
