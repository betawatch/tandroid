// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fx0 implements u32, ez4, vd {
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

    @Override // ez4
    public final Object n(Object obj) {
        return Boolean.valueOf(this.a.f.getKeyboardHeight() >= bm.M(20.0f));
    }

    @Override // vd
    public final void o(de deVar, int i) {
        this.a.m(false);
    }
}
