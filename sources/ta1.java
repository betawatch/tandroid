// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ta1 implements zt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ za1 b;

    public /* synthetic */ ta1(za1 za1Var, byte b) {
        this.a = b;
        this.b = za1Var;
    }

    @Override // zt3
    public final void a(tua tuaVar, float f, float f2) {
        byte b = this.a;
        za1 za1Var = this.b;
        switch (b) {
            case 0:
                za1Var.d0 = za1Var.P ? f / 500.0f : 1.0f - (f / 500.0f);
                za1Var.fragmentView.invalidate();
                break;
            default:
                za1Var.G = f / 500.0f;
                za1Var.fragmentView.invalidate();
                break;
        }
    }
}
