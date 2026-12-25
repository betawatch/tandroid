// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class f17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h17 b;
    public final /* synthetic */ int c;

    public /* synthetic */ f17(h17 h17Var, int i, byte b) {
        this.a = b;
        this.b = h17Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        h17 h17Var = this.b;
        switch (b) {
            case 0:
                try {
                    h17Var.b.o(i);
                    break;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 1:
                try {
                    h17Var.b.o(i);
                    break;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    h17Var.b.o(i);
                    break;
                } catch (Exception e3) {
                    rk4.g(e3, true);
                    return;
                }
            case 3:
                try {
                    h17Var.b.o(i);
                    break;
                } catch (Exception e4) {
                    rk4.g(e4, true);
                    return;
                }
            default:
                try {
                    h17Var.b.o(i);
                    break;
                } catch (Exception e5) {
                    rk4.g(e5, true);
                }
        }
    }
}
