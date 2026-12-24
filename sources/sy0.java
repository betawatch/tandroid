// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sy0 implements s52, l45, we {
    public final /* synthetic */ sz0 a;

    public /* synthetic */ sy0(sz0 sz0Var) {
        this.a = sz0Var;
    }

    @Override // s52
    public final void d(boolean z) {
        sz0 sz0Var = this.a;
        if (sz0Var.i0 && z) {
            return;
        }
        sz0Var.m(true);
    }

    @Override // l45
    public final Object l(Object obj) {
        return Boolean.valueOf(this.a.f.getKeyboardHeight() >= cn.M(20.0f));
    }

    @Override // we
    public final void y(ef efVar, int i) {
        this.a.m(false);
    }
}
