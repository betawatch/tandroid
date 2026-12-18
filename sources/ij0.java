// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ij0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kj0 b;

    public /* synthetic */ ij0(kj0 kj0Var, byte b) {
        this.a = b;
        this.b = kj0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kj0 kj0Var = this.b;
        switch (b) {
            case 0:
                kj0Var.a(null, false);
                break;
            default:
                kj0Var.b(true);
                break;
        }
    }
}
