// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qb1 implements av3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wb1 b;

    public /* synthetic */ qb1(wb1 wb1Var, byte b) {
        this.a = b;
        this.b = wb1Var;
    }

    @Override // av3
    public final void a(zxa zxaVar, float f, float f2) {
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
