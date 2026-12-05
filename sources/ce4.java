// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class ce4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ je4 b;
    public final /* synthetic */ ie4 c;

    public /* synthetic */ ce4(je4 je4Var, ie4 ie4Var, byte b) {
        this.a = b;
        this.b = je4Var;
        this.c = ie4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ie4 ie4Var = this.c;
        je4 je4Var = this.b;
        switch (b) {
            case 0:
                je4Var.k(ie4Var, null);
                ie4Var.f.freeResources();
                break;
            default:
                ie4Var.l = null;
                je4Var.H0.remove(ie4Var);
                ie4Var.k = true;
                break;
        }
    }
}
