// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class n29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t29 b;

    public /* synthetic */ n29(t29 t29Var, byte b) {
        this.a = b;
        this.b = t29Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t29 t29Var = this.b;
        switch (b) {
            case 0:
                t29Var.e0 = true;
                break;
            case 1:
                t29Var.u();
                break;
            default:
                if (!t29Var.k0) {
                    fy6 fy6Var = t29Var.J;
                    fy6Var.getClass();
                    fy6Var.g(t29Var);
                    break;
                }
                break;
        }
    }
}
