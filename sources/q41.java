// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class q41 implements fz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t41 b;
    public final /* synthetic */ fy2 c;

    public /* synthetic */ q41(fy2 fy2Var, t41 t41Var, byte b) {
        this.a = b;
        this.c = fy2Var;
        this.b = t41Var;
    }

    @Override // fz3
    public final void a(a8b a8bVar, float f, float f2) {
        byte b = this.a;
        t41 t41Var = this.b;
        fy2 fy2Var = this.c;
        switch (b) {
            case 0:
                ((ey) fy2Var).accept(Float.valueOf(t41Var.getTranslationY()));
                break;
            default:
                ((g82) fy2Var).accept(Float.valueOf(t41Var.getTranslationY()));
                break;
        }
    }
}
