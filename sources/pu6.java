// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class pu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ru6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ pu6(ru6 ru6Var, int i, byte b) {
        this.a = b;
        this.b = ru6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ru6 ru6Var = this.b;
        switch (b) {
            case 0:
                try {
                    ru6Var.b.o(i);
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 1:
                try {
                    ru6Var.b.o(i);
                    break;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    ru6Var.b.o(i);
                    break;
                } catch (Exception e3) {
                    cg4.g(e3, true);
                    return;
                }
            default:
                try {
                    ru6Var.b.o(i);
                    break;
                } catch (Exception e4) {
                    cg4.g(e4, true);
                }
        }
    }
}
