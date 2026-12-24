// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m52 implements we, s52, l45 {
    public final /* synthetic */ u52 a;

    public /* synthetic */ m52(u52 u52Var) {
        this.a = u52Var;
    }

    @Override // s52
    public final void d(boolean z) {
        u52 u52Var = this.a;
        if (u52Var.c0()) {
            return;
        }
        u52Var.a0.d(0.0f);
    }

    @Override // l45
    public final Object l(Object obj) {
        return Boolean.valueOf(this.a.d.B2.getKeyboardHeight() >= cn.M(20.0f));
    }

    @Override // we
    public final void y(ef efVar, int i) {
        this.a.d.dismiss();
    }
}
