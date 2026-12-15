// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tb1 implements qv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zb1 b;

    public /* synthetic */ tb1(zb1 zb1Var, byte b) {
        this.a = b;
        this.b = zb1Var;
    }

    @Override // qv3
    public final void a(mza mzaVar, float f, float f2) {
        byte b = this.a;
        zb1 zb1Var = this.b;
        switch (b) {
            case 0:
                zb1Var.d0 = zb1Var.P ? f / 500.0f : 1.0f - (f / 500.0f);
                zb1Var.fragmentView.invalidate();
                break;
            default:
                zb1Var.G = f / 500.0f;
                zb1Var.fragmentView.invalidate();
                break;
        }
    }
}
