// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ic8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rc8 b;

    public /* synthetic */ ic8(rc8 rc8Var, byte b) {
        this.a = b;
        this.b = rc8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rc8 rc8Var = this.b;
        switch (b) {
            case 0:
                wc8 wc8Var = rc8Var.x;
                sc8 sc8Var = wc8Var.K1;
                if (sc8Var != null) {
                    ujb ujbVar = ((ljb) sc8Var).d;
                    ujbVar.Z0 = false;
                    ujbVar.U();
                }
                wc8Var.e1(false);
                wc8Var.b3 = true;
                wc8Var.E0.E(true);
                break;
            case 1:
                wc8 wc8Var2 = rc8Var.x;
                wc8Var2.N3 = true;
                wc8Var2.setActive(false);
                break;
            case 2:
                wc8 wc8Var3 = rc8Var.x;
                wc8Var3.N3 = true;
                wc8Var3.setActive(false);
                break;
            default:
                ((ljb) rc8Var.x.K1).g(false);
                break;
        }
    }
}
