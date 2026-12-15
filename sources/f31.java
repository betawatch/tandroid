// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class f31 implements rv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i31 b;
    public final /* synthetic */ fw2 c;

    public /* synthetic */ f31(fw2 fw2Var, i31 i31Var, byte b) {
        this.a = b;
        this.c = fw2Var;
        this.b = i31Var;
    }

    @Override // rv3
    public final void a(nza nzaVar, float f, float f2) {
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
