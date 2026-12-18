// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ht3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qt3 b;

    public /* synthetic */ ht3(qt3 qt3Var, byte b) {
        this.a = b;
        this.b = qt3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qt3 qt3Var = this.b;
        switch (b) {
            case 0:
                qt3Var.h = true;
                qt3Var.d(null);
                break;
            case 1:
                qt3Var.d(null);
                break;
            case 2:
                qt3Var.d(null);
                break;
            default:
                qt3Var.f(2, "I recorded it this morning on my way to the office.");
                break;
        }
    }
}
