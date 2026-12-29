// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class i32 implements re, o32, g05 {
    public final /* synthetic */ q32 a;

    public /* synthetic */ i32(q32 q32Var) {
        this.a = q32Var;
    }

    @Override // o32
    public final void d(boolean z) {
        q32 q32Var = this.a;
        if (q32Var.d0()) {
            return;
        }
        q32Var.a0.d(0.0f);
    }

    @Override // g05
    public final Object k(Object obj) {
        return Boolean.valueOf(this.a.d.B2.getKeyboardHeight() >= nm.M(20.0f));
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        this.a.d.dismiss();
    }
}
