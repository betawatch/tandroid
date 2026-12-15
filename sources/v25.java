// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p35 b;
    public final /* synthetic */ xmc c;

    public /* synthetic */ v25(p35 p35Var, xmc xmcVar, byte b) {
        this.a = b;
        this.b = p35Var;
        this.c = xmcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xmc xmcVar = this.c;
        p35 p35Var = this.b;
        switch (b) {
            case 0:
                if (xmcVar != null) {
                    xmcVar.a(Boolean.FALSE);
                }
                p35Var.dismiss();
                break;
            case 1:
                if (xmcVar != null) {
                    xmcVar.a(Boolean.FALSE);
                }
                p35Var.dismiss();
                break;
            default:
                if (xmcVar != null) {
                    xmcVar.a(Boolean.FALSE);
                }
                p35Var.dismiss();
                break;
        }
    }
}
