// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p42 implements wd, v42, h35 {
    public final /* synthetic */ x42 a;

    public /* synthetic */ p42(x42 x42Var) {
        this.a = x42Var;
    }

    @Override // v42
    public final void d(boolean z) {
        x42 x42Var = this.a;
        if (x42Var.c0()) {
            return;
        }
        x42Var.a0.d(0.0f);
    }

    @Override // h35
    public final Object m(Object obj) {
        return Boolean.valueOf(this.a.d.B2.getKeyboardHeight() >= cm.M(20.0f));
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        this.a.d.dismiss();
    }
}
