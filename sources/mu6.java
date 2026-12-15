// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class mu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ou6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ mu6(ou6 ou6Var, int i, byte b) {
        this.a = b;
        this.b = ou6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ou6 ou6Var = this.b;
        switch (b) {
            case 0:
                try {
                    ou6Var.b.o(i);
                    break;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            case 1:
                try {
                    ou6Var.b.o(i);
                    break;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    ou6Var.b.o(i);
                    break;
                } catch (Exception e3) {
                    bg4.g(e3, true);
                    return;
                }
            default:
                try {
                    ou6Var.b.o(i);
                    break;
                } catch (Exception e4) {
                    bg4.g(e4, true);
                }
        }
    }
}
