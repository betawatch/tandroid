// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class v21 implements uu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y21 b;
    public final /* synthetic */ lv2 c;

    public /* synthetic */ v21(lv2 lv2Var, y21 y21Var, byte b) {
        this.a = b;
        this.c = lv2Var;
        this.b = y21Var;
    }

    @Override // uu3
    public final void a(axa axaVar, float f, float f2) {
        byte b = this.a;
        y21 y21Var = this.b;
        lv2 lv2Var = this.c;
        switch (b) {
            case 0:
                ((tw) lv2Var).accept(Float.valueOf(y21Var.getTranslationY()));
                break;
            default:
                ((j62) lv2Var).accept(Float.valueOf(y21Var.getTranslationY()));
                break;
        }
    }
}
