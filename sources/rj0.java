// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class rj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ak0 b;

    public /* synthetic */ rj0(ak0 ak0Var, byte b) {
        this.a = b;
        this.b = ak0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ak0 ak0Var = this.b;
        switch (b) {
            case 0:
                lk0 lk0Var = ak0Var.m0;
                l1e l1eVar = lk0Var.c;
                if (l1eVar == null) {
                    l1eVar = new ik0();
                    lk0Var.c = l1eVar;
                }
                l1eVar.b();
                break;
            default:
                ak0Var.m0.u = false;
                break;
        }
    }
}
