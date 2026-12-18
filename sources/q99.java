// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class q99 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aa9 b;

    public /* synthetic */ q99(aa9 aa9Var, byte b) {
        this.a = b;
        this.b = aa9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        aa9 aa9Var = this.b;
        switch (b) {
            case 0:
                aa9Var.c();
                break;
            case 1:
                aa9Var.d();
                break;
            case 2:
                aa9Var.g(false);
                break;
            default:
                aa9Var.e();
                break;
        }
    }
}
