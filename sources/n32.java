// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n32 implements vd, u32, bz4 {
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

    @Override // bz4
    public final Object n(Object obj) {
        return Boolean.valueOf(this.a.d.y2.getKeyboardHeight() >= bm.M(20.0f));
    }

    @Override // vd
    public final void o(de deVar, int i) {
        this.a.d.dismiss();
    }
}
