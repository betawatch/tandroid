// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tx0 implements v42, h35, wd {
    public final /* synthetic */ ty0 a;

    public /* synthetic */ tx0(ty0 ty0Var) {
        this.a = ty0Var;
    }

    @Override // v42
    public final void d(boolean z) {
        ty0 ty0Var = this.a;
        if (ty0Var.i0 && z) {
            return;
        }
        ty0Var.m(true);
    }

    @Override // h35
    public final Object m(Object obj) {
        return Boolean.valueOf(this.a.f.getKeyboardHeight() >= cm.M(20.0f));
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        this.a.m(false);
    }
}
