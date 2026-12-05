// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class pf6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ag6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ pf6(ag6 ag6Var, int i, byte b) {
        this.a = b;
        this.b = ag6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ag6 ag6Var = this.b;
        switch (b) {
            case 0:
                ag6Var.P = false;
                ag6Var.j(i);
                break;
            case 1:
                ag6Var.P = false;
                ag6Var.j(i);
                break;
            case 2:
                ag6Var.Z0(i, null, true, null);
                break;
            default:
                ag6Var.Z0(i, null, true, null);
                break;
        }
    }
}
