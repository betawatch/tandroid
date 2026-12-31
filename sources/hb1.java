// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class hb1 implements qu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nb1 b;

    public /* synthetic */ hb1(nb1 nb1Var, byte b) {
        this.a = b;
        this.b = nb1Var;
    }

    @Override // qu3
    public final void a(ata ataVar, float f, float f2) {
        byte b = this.a;
        nb1 nb1Var = this.b;
        switch (b) {
            case 0:
                nb1Var.g0 = nb1Var.S ? f / 500.0f : 1.0f - (f / 500.0f);
                nb1Var.fragmentView.invalidate();
                break;
            default:
                nb1Var.J = f / 500.0f;
                nb1Var.fragmentView.invalidate();
                break;
        }
    }
}
