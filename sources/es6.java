// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class es6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gs6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ es6(gs6 gs6Var, int i, byte b) {
        this.a = b;
        this.b = gs6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        gs6 gs6Var = this.b;
        switch (b) {
            case 0:
                try {
                    gs6Var.b.n(i);
                    break;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 1:
                try {
                    gs6Var.b.n(i);
                    break;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    gs6Var.b.n(i);
                    break;
                } catch (Exception e3) {
                    ue4.g(e3, true);
                    return;
                }
            default:
                try {
                    gs6Var.b.n(i);
                    break;
                } catch (Exception e4) {
                    ue4.g(e4, true);
                }
        }
    }
}
