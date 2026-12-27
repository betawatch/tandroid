// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e52 implements ve, k52, f45 {
    public final /* synthetic */ m52 a;

    public /* synthetic */ e52(m52 m52Var) {
        this.a = m52Var;
    }

    @Override // k52
    public final void e(boolean z) {
        m52 m52Var = this.a;
        if (m52Var.c0()) {
            return;
        }
        m52Var.a0.d(0.0f);
    }

    @Override // f45
    public final Object k(Object obj) {
        return Boolean.valueOf(this.a.d.B2.getKeyboardHeight() >= an.M(20.0f));
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        this.a.d.dismiss();
    }
}
