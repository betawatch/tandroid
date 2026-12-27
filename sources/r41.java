// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class r41 implements gz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u41 b;
    public final /* synthetic */ gy2 c;

    public /* synthetic */ r41(gy2 gy2Var, u41 u41Var, byte b) {
        this.a = b;
        this.c = gy2Var;
        this.b = u41Var;
    }

    @Override // gz3
    public final void a(z8b z8bVar, float f, float f2) {
        byte b = this.a;
        u41 u41Var = this.b;
        gy2 gy2Var = this.c;
        switch (b) {
            case 0:
                ((ey) gy2Var).accept(Float.valueOf(u41Var.getTranslationY()));
                break;
            default:
                ((h82) gy2Var).accept(Float.valueOf(u41Var.getTranslationY()));
                break;
        }
    }
}
