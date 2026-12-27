// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f52 implements ve, l52, g45 {
    public final /* synthetic */ n52 a;

    public /* synthetic */ f52(n52 n52Var) {
        this.a = n52Var;
    }

    @Override // l52
    public final void e(boolean z) {
        n52 n52Var = this.a;
        if (n52Var.c0()) {
            return;
        }
        n52Var.a0.d(0.0f);
    }

    @Override // g45
    public final Object k(Object obj) {
        return Boolean.valueOf(this.a.d.B2.getKeyboardHeight() >= an.M(20.0f));
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        this.a.d.dismiss();
    }
}
