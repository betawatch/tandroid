// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i32 implements nd, p32, fy4 {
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

    @Override // fy4
    public final Object m(Object obj) {
        return Boolean.valueOf(this.a.d.y2.getKeyboardHeight() >= pl.M(20.0f));
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        this.a.d.dismiss();
    }
}
