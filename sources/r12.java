// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class r12 implements te, x12, wv4 {
    public final /* synthetic */ z12 a;

    public /* synthetic */ r12(z12 z12Var) {
        this.a = z12Var;
    }

    @Override // x12
    public final void d(boolean z) {
        z12 z12Var = this.a;
        if (z12Var.c0()) {
            return;
        }
        z12Var.a0.d(0.0f);
    }

    @Override // wv4
    public final Object j(Object obj) {
        return Boolean.valueOf(this.a.d.B2.getKeyboardHeight() >= pm.M(20.0f));
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        this.a.d.dismiss();
    }
}
