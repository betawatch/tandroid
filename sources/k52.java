// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class k52 implements we, q52, j45 {
    public final /* synthetic */ s52 a;

    public /* synthetic */ k52(s52 s52Var) {
        this.a = s52Var;
    }

    @Override // q52
    public final void d(boolean z) {
        s52 s52Var = this.a;
        if (s52Var.c0()) {
            return;
        }
        s52Var.a0.d(0.0f);
    }

    @Override // j45
    public final Object l(Object obj) {
        return Boolean.valueOf(this.a.d.B2.getKeyboardHeight() >= cn.M(20.0f));
    }

    @Override // we
    public final void y(ef efVar, int i) {
        this.a.d.dismiss();
    }
}
