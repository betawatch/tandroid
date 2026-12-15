// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw0 b;
    public final /* synthetic */ String c;

    public /* synthetic */ sv0(zw0 zw0Var, String str, byte b) {
        this.a = b;
        this.b = zw0Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        zw0 zw0Var = this.b;
        switch (b) {
            case 0:
                uw0 uw0Var = zw0Var.a;
                if (uw0Var != null) {
                    uw0Var.c(str);
                    break;
                }
                break;
            default:
                zw0Var.O = false;
                zw0Var.Q = 0L;
                zw0Var.U = false;
                zw0Var.b = str;
                zw0Var.a();
                uw0 uw0Var2 = zw0Var.a;
                if (uw0Var2 != null) {
                    uw0Var2.onResume();
                    zw0Var.a.loadUrl(str);
                    break;
                }
                break;
        }
    }
}
