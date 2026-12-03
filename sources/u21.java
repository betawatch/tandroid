// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class u21 implements su3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x21 b;
    public final /* synthetic */ lv2 c;

    public /* synthetic */ u21(lv2 lv2Var, x21 x21Var, byte b) {
        this.a = b;
        this.c = lv2Var;
        this.b = x21Var;
    }

    @Override // su3
    public final void a(nva nvaVar, float f, float f2) {
        byte b = this.a;
        x21 x21Var = this.b;
        lv2 lv2Var = this.c;
        switch (b) {
            case 0:
                ((sw) lv2Var).accept(Float.valueOf(x21Var.getTranslationY()));
                break;
            default:
                ((j62) lv2Var).accept(Float.valueOf(x21Var.getTranslationY()));
                break;
        }
    }
}
