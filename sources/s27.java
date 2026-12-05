// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class s27 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y27 b;
    public final /* synthetic */ bn8 c;

    public /* synthetic */ s27(y27 y27Var, bn8 bn8Var, byte b) {
        this.a = b;
        this.b = y27Var;
        this.c = bn8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bn8 bn8Var = this.c;
        y27 y27Var = this.b;
        switch (b) {
            case 0:
                y27Var.p.U(y27Var.f0(bn8Var));
                y27Var.l.w(bn8Var.q().a(17) ? bn8Var.y0() : nzb.a);
                break;
            default:
                y27Var.p.U(y27Var.f0(bn8Var));
                break;
        }
    }
}
