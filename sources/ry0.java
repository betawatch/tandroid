// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class ry0 implements q52, j45, we {
    public final /* synthetic */ rz0 a;

    public /* synthetic */ ry0(rz0 rz0Var) {
        this.a = rz0Var;
    }

    @Override // q52
    public final void d(boolean z) {
        rz0 rz0Var = this.a;
        if (rz0Var.i0 && z) {
            return;
        }
        rz0Var.m(true);
    }

    @Override // j45
    public final Object l(Object obj) {
        return Boolean.valueOf(this.a.f.getKeyboardHeight() >= cn.M(20.0f));
    }

    @Override // we
    public final void y(ef efVar, int i) {
        this.a.m(false);
    }
}
