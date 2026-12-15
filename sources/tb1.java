// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tb1 implements ov3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zb1 b;

    public /* synthetic */ tb1(zb1 zb1Var, byte b) {
        this.a = b;
        this.b = zb1Var;
    }

    @Override // ov3
    public final void a(jza jzaVar, float f, float f2) {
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
