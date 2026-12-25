// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class fb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lb7 b;
    public final /* synthetic */ pw8 c;

    public /* synthetic */ fb7(lb7 lb7Var, pw8 pw8Var, byte b) {
        this.a = b;
        this.b = lb7Var;
        this.c = pw8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pw8 pw8Var = this.c;
        lb7 lb7Var = this.b;
        switch (b) {
            case 0:
                lb7Var.p.P(lb7Var.f0(pw8Var));
                lb7Var.l.w(pw8Var.q().a(17) ? pw8Var.y0() : lbc.a);
                break;
            default:
                lb7Var.p.P(lb7Var.f0(pw8Var));
                break;
        }
    }
}
