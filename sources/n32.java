// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n32 implements vd, u32, dz4 {
    public final /* synthetic */ w32 a;

    public /* synthetic */ n32(w32 w32Var) {
        this.a = w32Var;
    }

    @Override // u32
    public final void c(boolean z) {
        w32 w32Var = this.a;
        if (w32Var.d0()) {
            return;
        }
        w32Var.U.d(0.0f);
    }

    @Override // dz4
    public final Object n(Object obj) {
        return Boolean.valueOf(this.a.d.y2.getKeyboardHeight() >= bm.M(20.0f));
    }

    @Override // vd
    public final void o(de deVar, int i) {
        this.a.d.dismiss();
    }
}
