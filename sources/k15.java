// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k15 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l15 b;

    public /* synthetic */ k15(l15 l15Var, byte b) {
        this.a = b;
        this.b = l15Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l15 l15Var = this.b;
        switch (b) {
            case 0:
                if (l15Var.d.N == l15Var) {
                    l15Var.d.d0 = false;
                    l15Var.d.e0 = null;
                    l15Var.d.h();
                    break;
                }
                break;
            default:
                if (l15Var.d.N == l15Var && !l15Var.b) {
                    l15Var.d.d0 = true;
                    Runnable runnable = l15Var.d.e0;
                    l15Var.d.e0 = null;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
