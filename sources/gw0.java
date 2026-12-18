// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gw0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nx0 b;
    public final /* synthetic */ String c;

    public /* synthetic */ gw0(nx0 nx0Var, String str, byte b) {
        this.a = b;
        this.b = nx0Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        nx0 nx0Var = this.b;
        switch (b) {
            case 0:
                ix0 ix0Var = nx0Var.a;
                if (ix0Var != null) {
                    ix0Var.c(str);
                    break;
                }
                break;
            default:
                nx0Var.R = false;
                nx0Var.T = 0L;
                nx0Var.a0 = false;
                nx0Var.b = str;
                nx0Var.a();
                ix0 ix0Var2 = nx0Var.a;
                if (ix0Var2 != null) {
                    ix0Var2.onResume();
                    nx0Var.a.loadUrl(str);
                    break;
                }
                break;
        }
    }
}
