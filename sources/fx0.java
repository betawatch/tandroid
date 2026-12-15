// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fx0 implements u32, bz4, vd {
    public final /* synthetic */ fy0 a;

    public /* synthetic */ fx0(fy0 fy0Var) {
        this.a = fy0Var;
    }

    @Override // u32
    public final void c(boolean z) {
        fy0 fy0Var = this.a;
        if (fy0Var.f0 && z) {
            return;
        }
        fy0Var.m(true);
    }

    @Override // bz4
    public final Object n(Object obj) {
        return Boolean.valueOf(this.a.f.getKeyboardHeight() >= bm.M(20.0f));
    }

    @Override // vd
    public final void o(de deVar, int i) {
        this.a.m(false);
    }
}
