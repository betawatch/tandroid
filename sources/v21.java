// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class v21 implements tu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y21 b;
    public final /* synthetic */ mv2 c;

    public /* synthetic */ v21(mv2 mv2Var, y21 y21Var, byte b) {
        this.a = b;
        this.c = mv2Var;
        this.b = y21Var;
    }

    @Override // tu3
    public final void a(nva nvaVar, float f, float f2) {
        byte b = this.a;
        y21 y21Var = this.b;
        mv2 mv2Var = this.c;
        switch (b) {
            case 0:
                ((tw) mv2Var).accept(Float.valueOf(y21Var.getTranslationY()));
                break;
            default:
                ((k62) mv2Var).accept(Float.valueOf(y21Var.getTranslationY()));
                break;
        }
    }
}
