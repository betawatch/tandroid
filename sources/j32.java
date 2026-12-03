// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j32 implements nd, q32, xx4 {
    public final /* synthetic */ s32 a;

    public /* synthetic */ j32(s32 s32Var) {
        this.a = s32Var;
    }

    @Override // q32
    public final void c(boolean z) {
        s32 s32Var = this.a;
        if (s32Var.c0()) {
            return;
        }
        s32Var.U.d(0.0f);
    }

    @Override // xx4
    public final Object j(Object obj) {
        return Boolean.valueOf(this.a.d.y2.getKeyboardHeight() >= pl.M(20.0f));
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        this.a.d.dismiss();
    }
}
