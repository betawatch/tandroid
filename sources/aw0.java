// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aw0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hx0 b;
    public final /* synthetic */ String c;

    public /* synthetic */ aw0(hx0 hx0Var, String str, byte b) {
        this.a = b;
        this.b = hx0Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        hx0 hx0Var = this.b;
        switch (b) {
            case 0:
                cx0 cx0Var = hx0Var.a;
                if (cx0Var != null) {
                    cx0Var.c(str);
                    break;
                }
                break;
            default:
                hx0Var.R = false;
                hx0Var.T = 0L;
                hx0Var.a0 = false;
                hx0Var.b = str;
                hx0Var.a();
                cx0 cx0Var2 = hx0Var.a;
                if (cx0Var2 != null) {
                    cx0Var2.onResume();
                    hx0Var.a.loadUrl(str);
                    break;
                }
                break;
        }
    }
}
