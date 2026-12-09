// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qb1 implements cv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wb1 b;

    public /* synthetic */ qb1(wb1 wb1Var, byte b) {
        this.a = b;
        this.b = wb1Var;
    }

    @Override // cv3
    public final void a(fya fyaVar, float f, float f2) {
        byte b = this.a;
        wb1 wb1Var = this.b;
        switch (b) {
            case 0:
                wb1Var.d0 = wb1Var.P ? f / 500.0f : 1.0f - (f / 500.0f);
                wb1Var.fragmentView.invalidate();
                break;
            default:
                wb1Var.G = f / 500.0f;
                wb1Var.fragmentView.invalidate();
                break;
        }
    }
}
