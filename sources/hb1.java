// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hb1 implements zt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nb1 b;

    public /* synthetic */ hb1(nb1 nb1Var, byte b) {
        this.a = b;
        this.b = nb1Var;
    }

    @Override // zt3
    public final void a(qsa qsaVar, float f, float f2) {
        byte b = this.a;
        nb1 nb1Var = this.b;
        switch (b) {
            case 0:
                nb1Var.d0 = nb1Var.P ? f / 500.0f : 1.0f - (f / 500.0f);
                nb1Var.fragmentView.invalidate();
                break;
            default:
                nb1Var.G = f / 500.0f;
                nb1Var.fragmentView.invalidate();
                break;
        }
    }
}
