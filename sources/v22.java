// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v22 implements ed, c32, bx4 {
    public final /* synthetic */ e32 a;

    public /* synthetic */ v22(e32 e32Var) {
        this.a = e32Var;
    }

    @Override // c32
    public final void c(boolean z) {
        e32 e32Var = this.a;
        if (e32Var.c0()) {
            return;
        }
        e32Var.U.d(0.0f);
    }

    @Override // bx4
    public final Object j(Object obj) {
        return Boolean.valueOf(this.a.d.y2.getKeyboardHeight() >= gl.M(20.0f));
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        this.a.d.dismiss();
    }
}
