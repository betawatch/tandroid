// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j38 b;
    public final /* synthetic */ gw9 c;

    public /* synthetic */ o28(j38 j38Var, gw9 gw9Var, byte b) {
        this.a = b;
        this.b = j38Var;
        this.c = gw9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gw9 gw9Var = this.c;
        j38 j38Var = this.b;
        switch (b) {
            case 0:
                j38Var.E0(gw9Var, true);
                break;
            default:
                j38Var.D0(gw9Var);
                break;
        }
    }
}
