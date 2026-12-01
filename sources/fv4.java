// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fv4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gv4 b;

    public /* synthetic */ fv4(gv4 gv4Var, byte b) {
        this.a = b;
        this.b = gv4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gv4 gv4Var = this.b;
        switch (b) {
            case 0:
                if (gv4Var.d.K == gv4Var) {
                    gv4Var.d.a0 = false;
                    gv4Var.d.b0 = null;
                    gv4Var.d.h();
                    break;
                }
                break;
            default:
                if (gv4Var.d.K == gv4Var && !gv4Var.b) {
                    gv4Var.d.a0 = true;
                    Runnable runnable = gv4Var.d.b0;
                    gv4Var.d.b0 = null;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
