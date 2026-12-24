// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qb1 implements sv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wb1 b;

    public /* synthetic */ qb1(wb1 wb1Var, byte b) {
        this.a = b;
        this.b = wb1Var;
    }

    @Override // sv3
    public final void a(l1b l1bVar, float f, float f2) {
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
