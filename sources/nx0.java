// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class nx0 implements o32, g05, re {
    public final /* synthetic */ ny0 a;

    public /* synthetic */ nx0(ny0 ny0Var) {
        this.a = ny0Var;
    }

    @Override // o32
    public final void d(boolean z) {
        ny0 ny0Var = this.a;
        if (ny0Var.i0 && z) {
            return;
        }
        ny0Var.m(true);
    }

    @Override // g05
    public final Object k(Object obj) {
        return Boolean.valueOf(this.a.f.getKeyboardHeight() >= nm.M(20.0f));
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        this.a.m(false);
    }
}
