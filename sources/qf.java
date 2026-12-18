// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jr7 b;

    public /* synthetic */ qf(jr7 jr7Var, byte b) {
        this.a = b;
        this.b = jr7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jr7 jr7Var = this.b;
        switch (b) {
            case 0:
                jr7Var.m(false);
                break;
            case 1:
                jr7Var.m(false);
                break;
            default:
                jr7Var.m(true);
                break;
        }
    }
}
