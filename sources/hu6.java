// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class hu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sw6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;

    public /* synthetic */ hu6(sw6 sw6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = sw6Var;
        this.c = z;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        sw6 sw6Var = this.b;
        switch (b) {
            case 0:
                sw6Var.r0[z ? 1 : 0] = i;
                break;
            default:
                sw6Var.x0[z ? 1 : 0] = false;
                sw6Var.y0[z ? 1 : 0] = true;
                sw6Var.r0[z ? 1 : 0] = i;
                break;
        }
    }
}
