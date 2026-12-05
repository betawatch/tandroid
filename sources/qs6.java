// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class qs6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ss6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ qs6(ss6 ss6Var, int i, byte b) {
        this.a = b;
        this.b = ss6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ss6 ss6Var = this.b;
        switch (b) {
            case 0:
                try {
                    ss6Var.b.n(i);
                    break;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 1:
                try {
                    ss6Var.b.n(i);
                    break;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    ss6Var.b.n(i);
                    break;
                } catch (Exception e3) {
                    ef4.g(e3, true);
                    return;
                }
            default:
                try {
                    ss6Var.b.n(i);
                    break;
                } catch (Exception e4) {
                    ef4.g(e4, true);
                }
        }
    }
}
