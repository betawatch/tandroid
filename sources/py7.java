// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class py7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ty7 b;

    public /* synthetic */ py7(ty7 ty7Var, byte b) {
        this.a = b;
        this.b = ty7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ty7 ty7Var = this.b;
        switch (b) {
            case 0:
                if (ty7Var.g2) {
                    ty7Var.g2 = false;
                    ty7Var.Y1.setLoading(false);
                    ty7Var.V0();
                    break;
                }
                break;
            case 1:
                if (!ty7Var.e2) {
                    ty7Var.e2 = true;
                    ty7Var.d2 = false;
                    ty7Var.c2 = false;
                    ty7Var.dismiss();
                    Runnable runnable = ty7Var.m2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!ty7Var.f2) {
                    ty7Var.f2 = true;
                    na5 na5Var = ty7Var.o2;
                    if (na5Var != null) {
                        na5Var.run();
                        break;
                    }
                }
                break;
            case 2:
                ty7Var.U0();
                break;
            default:
                ty7Var.dismiss();
                break;
        }
    }
}
