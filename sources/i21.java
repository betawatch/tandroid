// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
