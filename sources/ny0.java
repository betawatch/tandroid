// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ny0 implements l52, g45, ve {
    public final /* synthetic */ nz0 a;

    public /* synthetic */ ny0(nz0 nz0Var) {
        this.a = nz0Var;
    }

    @Override // l52
    public final void e(boolean z) {
        nz0 nz0Var = this.a;
        if (nz0Var.i0 && z) {
            return;
        }
        nz0Var.m(true);
    }

    @Override // g45
    public final Object k(Object obj) {
        return Boolean.valueOf(this.a.f.getKeyboardHeight() >= an.M(20.0f));
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        this.a.m(false);
    }
}
