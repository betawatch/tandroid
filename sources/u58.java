// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class u58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v58 b;
    public final /* synthetic */ Throwable c;

    public /* synthetic */ u58(v58 v58Var, Throwable th, byte b) {
        this.a = b;
        this.b = v58Var;
        this.c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Throwable th = this.c;
        v58 v58Var = this.b;
        switch (b) {
            case 0:
                v58Var.e = "failed: " + th.getMessage();
                break;
            default:
                v58Var.e = "benchmark failed: " + th.getMessage();
                break;
        }
    }
}
