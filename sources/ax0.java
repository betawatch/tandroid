// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ax0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hy0 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ax0(hy0 hy0Var, String str, byte b) {
        this.a = b;
        this.b = hy0Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        hy0 hy0Var = this.b;
        switch (b) {
            case 0:
                cy0 cy0Var = hy0Var.a;
                if (cy0Var != null) {
                    cy0Var.c(str);
                    break;
                }
                break;
            default:
                hy0Var.R = false;
                hy0Var.T = 0L;
                hy0Var.a0 = false;
                hy0Var.b = str;
                hy0Var.a();
                cy0 cy0Var2 = hy0Var.a;
                if (cy0Var2 != null) {
                    cy0Var2.onResume();
                    hy0Var.a.loadUrl(str);
                    break;
                }
                break;
        }
    }
}
