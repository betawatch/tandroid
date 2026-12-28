// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class p31 implements fw3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s31 b;
    public final /* synthetic */ ov2 c;

    public /* synthetic */ p31(ov2 ov2Var, s31 s31Var, byte b) {
        this.a = b;
        this.c = ov2Var;
        this.b = s31Var;
    }

    @Override // fw3
    public final void a(xxa xxaVar, float f, float f2) {
        byte b = this.a;
        s31 s31Var = this.b;
        ov2 ov2Var = this.c;
        switch (b) {
            case 0:
                ((px) ov2Var).accept(Float.valueOf(s31Var.getTranslationY()));
                break;
            default:
                ((h62) ov2Var).accept(Float.valueOf(s31Var.getTranslationY()));
                break;
        }
    }
}
