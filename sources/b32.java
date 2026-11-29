// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b32 implements fe, i32, fw4 {
    public final /* synthetic */ k32 a;

    public /* synthetic */ b32(k32 k32Var) {
        this.a = k32Var;
    }

    @Override // i32
    public final void d(boolean z) {
        k32 k32Var = this.a;
        if (k32Var.O()) {
            return;
        }
        k32Var.K.d(0.0f);
    }

    @Override // fw4
    public final Object j(Object obj) {
        return Boolean.valueOf(this.a.b.o3.getKeyboardHeight() >= hm.L(20.0f));
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        this.a.b.dismiss();
    }
}
