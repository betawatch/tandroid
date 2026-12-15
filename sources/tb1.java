// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tb1 implements rv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zb1 b;

    public /* synthetic */ tb1(zb1 zb1Var, byte b) {
        this.a = b;
        this.b = zb1Var;
    }

    @Override // rv3
    public final void a(pza pzaVar, float f, float f2) {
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
