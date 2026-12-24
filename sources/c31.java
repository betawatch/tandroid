// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class c31 implements sv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f31 b;
    public final /* synthetic */ dw2 c;

    public /* synthetic */ c31(dw2 dw2Var, f31 f31Var, byte b) {
        this.a = b;
        this.c = dw2Var;
        this.b = f31Var;
    }

    @Override // sv3
    public final void a(l1b l1bVar, float f, float f2) {
        byte b = this.a;
        f31 f31Var = this.b;
        dw2 dw2Var = this.c;
        switch (b) {
            case 0:
                ((dx) dw2Var).accept(Float.valueOf(f31Var.getTranslationY()));
                break;
            default:
                ((j62) dw2Var).accept(Float.valueOf(f31Var.getTranslationY()));
                break;
        }
    }
}
