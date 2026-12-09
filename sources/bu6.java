// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class bu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ du6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ bu6(du6 du6Var, int i, byte b) {
        this.a = b;
        this.b = du6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        du6 du6Var = this.b;
        switch (b) {
            case 0:
                try {
                    du6Var.b.o(i);
                    break;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 1:
                try {
                    du6Var.b.o(i);
                    break;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    du6Var.b.o(i);
                    break;
                } catch (Exception e3) {
                    mf4.g(e3, true);
                    return;
                }
            default:
                try {
                    du6Var.b.o(i);
                    break;
                } catch (Exception e4) {
                    mf4.g(e4, true);
                }
        }
    }
}
