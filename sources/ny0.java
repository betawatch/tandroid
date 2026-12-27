// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ny0 implements k52, f45, ve {
    public final /* synthetic */ nz0 a;

    public /* synthetic */ ny0(nz0 nz0Var) {
        this.a = nz0Var;
    }

    @Override // k52
    public final void e(boolean z) {
        nz0 nz0Var = this.a;
        if (nz0Var.i0 && z) {
            return;
        }
        nz0Var.m(true);
    }

    @Override // f45
    public final Object k(Object obj) {
        return Boolean.valueOf(this.a.f.getKeyboardHeight() >= an.M(20.0f));
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        this.a.m(false);
    }
}
