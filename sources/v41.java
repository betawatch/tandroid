// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class v41 implements kz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y41 b;
    public final /* synthetic */ my2 c;

    public /* synthetic */ v41(my2 my2Var, y41 y41Var, byte b) {
        this.a = b;
        this.c = my2Var;
        this.b = y41Var;
    }

    @Override // kz3
    public final void a(h8b h8bVar, float f, float f2) {
        byte b = this.a;
        y41 y41Var = this.b;
        my2 my2Var = this.c;
        switch (b) {
            case 0:
                ((gy) my2Var).accept(Float.valueOf(y41Var.getTranslationY()));
                break;
            default:
                ((m82) my2Var).accept(Float.valueOf(y41Var.getTranslationY()));
                break;
        }
    }
}
