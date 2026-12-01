// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class i21 implements yt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l21 b;
    public final /* synthetic */ su2 c;

    public /* synthetic */ i21(su2 su2Var, l21 l21Var, byte b) {
        this.a = b;
        this.c = su2Var;
        this.b = l21Var;
    }

    @Override // yt3
    public final void a(uua uuaVar, float f, float f2) {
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
