// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class nt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pt3 b;
    public final /* synthetic */ qt3 c;

    public /* synthetic */ nt3(pt3 pt3Var, qt3 qt3Var, byte b) {
        this.a = b;
        this.b = pt3Var;
        this.c = qt3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qt3 qt3Var = this.c;
        pt3 pt3Var = this.b;
        switch (b) {
            case 0:
                qt3Var.I(pt3Var.a, pt3Var.b);
                break;
            default:
                qt3Var.y(pt3Var.a, pt3Var.b);
                break;
        }
    }
}
