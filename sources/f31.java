// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class f31 implements cv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i31 b;
    public final /* synthetic */ vv2 c;

    public /* synthetic */ f31(vv2 vv2Var, i31 i31Var, byte b) {
        this.a = b;
        this.c = vv2Var;
        this.b = i31Var;
    }

    @Override // cv3
    public final void a(fya fyaVar, float f, float f2) {
        byte b = this.a;
        i31 i31Var = this.b;
        vv2 vv2Var = this.c;
        switch (b) {
            case 0:
                ((dx) vv2Var).accept(Float.valueOf(i31Var.getTranslationY()));
                break;
            default:
                ((s62) vv2Var).accept(Float.valueOf(i31Var.getTranslationY()));
                break;
        }
    }
}
