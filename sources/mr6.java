// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class mr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ or6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ mr6(or6 or6Var, int i, byte b) {
        this.a = b;
        this.b = or6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        or6 or6Var = this.b;
        switch (b) {
            case 0:
                try {
                    or6Var.b.n(i);
                    break;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            case 1:
                try {
                    or6Var.b.n(i);
                    break;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    or6Var.b.n(i);
                    break;
                } catch (Exception e3) {
                    ae4.g(e3, true);
                    return;
                }
            default:
                try {
                    or6Var.b.n(i);
                    break;
                } catch (Exception e4) {
                    ae4.g(e4, true);
                }
        }
    }
}
