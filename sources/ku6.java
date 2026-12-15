// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ku6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mu6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ku6(mu6 mu6Var, int i, byte b) {
        this.a = b;
        this.b = mu6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        mu6 mu6Var = this.b;
        switch (b) {
            case 0:
                try {
                    mu6Var.b.o(i);
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 1:
                try {
                    mu6Var.b.o(i);
                    break;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    mu6Var.b.o(i);
                    break;
                } catch (Exception e3) {
                    zf4.g(e3, true);
                    return;
                }
            default:
                try {
                    mu6Var.b.o(i);
                    break;
                } catch (Exception e4) {
                    zf4.g(e4, true);
                }
        }
    }
}
