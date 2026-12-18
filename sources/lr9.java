// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nr9 b;

    public /* synthetic */ lr9(nr9 nr9Var, byte b) {
        this.a = b;
        this.b = nr9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nr9 nr9Var = this.b;
        switch (b) {
            case 0:
                int i = nr9Var.a;
                or9 or9Var = nr9Var.w;
                if (i != 0) {
                    or9Var.onBackPressed();
                    break;
                } else {
                    or9Var.dismiss();
                    break;
                }
            default:
                cm.H3(nr9Var.n.d);
                break;
        }
    }
}
