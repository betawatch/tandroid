// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class nf6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yw5 b;
    public final /* synthetic */ wf6 c;

    public /* synthetic */ nf6(yw5 yw5Var, wf6 wf6Var, byte b) {
        this.a = b;
        this.b = yw5Var;
        this.c = wf6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wf6 wf6Var = this.c;
        yw5 yw5Var = this.b;
        switch (b) {
            case 0:
                yw5Var.run();
                wf6Var.a();
                break;
            default:
                yw5Var.run();
                wf6Var.a();
                break;
        }
    }
}
