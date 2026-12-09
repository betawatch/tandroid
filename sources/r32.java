// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r32 implements vd, y32, py4 {
    public final /* synthetic */ a42 a;

    public /* synthetic */ r32(a42 a42Var) {
        this.a = a42Var;
    }

    @Override // y32
    public final void e(boolean z) {
        a42 a42Var = this.a;
        if (a42Var.c0()) {
            return;
        }
        a42Var.U.d(0.0f);
    }

    @Override // py4
    public final Object h(Object obj) {
        return Boolean.valueOf(this.a.d.y2.getKeyboardHeight() >= bm.M(20.0f));
    }

    @Override // vd
    public final void m(de deVar, int i) {
        this.a.d.dismiss();
    }
}
