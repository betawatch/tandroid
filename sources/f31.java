// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class f31 implements qv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i31 b;
    public final /* synthetic */ fw2 c;

    public /* synthetic */ f31(fw2 fw2Var, i31 i31Var, byte b) {
        this.a = b;
        this.c = fw2Var;
        this.b = i31Var;
    }

    @Override // qv3
    public final void a(mza mzaVar, float f, float f2) {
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
