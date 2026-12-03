// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i32 implements md, p32, vx4 {
    public final /* synthetic */ r32 a;

    public /* synthetic */ i32(r32 r32Var) {
        this.a = r32Var;
    }

    @Override // p32
    public final void c(boolean z) {
        r32 r32Var = this.a;
        if (r32Var.c0()) {
            return;
        }
        r32Var.U.d(0.0f);
    }

    @Override // vx4
    public final Object j(Object obj) {
        return Boolean.valueOf(this.a.d.y2.getKeyboardHeight() >= ol.M(20.0f));
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        this.a.d.dismiss();
    }
}
