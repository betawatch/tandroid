// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ha1 implements at3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ na1 b;

    public /* synthetic */ ha1(na1 na1Var, byte b) {
        this.a = b;
        this.b = na1Var;
    }

    @Override // at3
    public final void a(hsa hsaVar, float f, float f2) {
        byte b = this.a;
        na1 na1Var = this.b;
        switch (b) {
            case 0:
                na1Var.d0 = na1Var.P ? f / 500.0f : 1.0f - (f / 500.0f);
                na1Var.fragmentView.invalidate();
                break;
            default:
                na1Var.G = f / 500.0f;
                na1Var.fragmentView.invalidate();
                break;
        }
    }
}
