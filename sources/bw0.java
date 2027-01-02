// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bw0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw0 b;

    public /* synthetic */ bw0(cw0 cw0Var, byte b) {
        this.a = b;
        this.b = cw0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cw0 cw0Var = this.b;
        switch (b) {
            case 0:
                ow0 ow0Var = cw0Var.e;
                sw0 sw0Var = ow0Var.U;
                if (sw0Var != null) {
                    ow0Var.h = false;
                    sw0Var.B(false, null);
                    break;
                }
                break;
            case 1:
                sw0 sw0Var2 = cw0Var.e.U;
                if (sw0Var2 != null) {
                    sw0Var2.G(!r2.canGoBack(), !r2.canGoForward());
                    break;
                }
                break;
            default:
                i4h.u(cw0Var.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
        }
    }
}
