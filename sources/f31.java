// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class f31 implements ov3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i31 b;
    public final /* synthetic */ fw2 c;

    public /* synthetic */ f31(fw2 fw2Var, i31 i31Var, byte b) {
        this.a = b;
        this.c = fw2Var;
        this.b = i31Var;
    }

    @Override // ov3
    public final void a(jza jzaVar, float f, float f2) {
        byte b = this.a;
        i31 i31Var = this.b;
        fw2 fw2Var = this.c;
        switch (b) {
            case 0:
                ((dx) fw2Var).accept(Float.valueOf(i31Var.getTranslationY()));
                break;
            default:
                ((p62) fw2Var).accept(Float.valueOf(i31Var.getTranslationY()));
                break;
        }
    }
}
