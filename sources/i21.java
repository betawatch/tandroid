// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class i21 implements zt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l21 b;
    public final /* synthetic */ su2 c;

    public /* synthetic */ i21(su2 su2Var, l21 l21Var, byte b) {
        this.a = b;
        this.c = su2Var;
        this.b = l21Var;
    }

    @Override // zt3
    public final void a(tua tuaVar, float f, float f2) {
        byte b = this.a;
        l21 l21Var = this.b;
        su2 su2Var = this.c;
        switch (b) {
            case 0:
                ((fw) su2Var).accept(Float.valueOf(l21Var.getTranslationY()));
                break;
            default:
                ((w52) su2Var).accept(Float.valueOf(l21Var.getTranslationY()));
                break;
        }
    }
}
