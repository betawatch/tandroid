// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mv0 b;

    public /* synthetic */ lv0(mv0 mv0Var, byte b) {
        this.a = b;
        this.b = mv0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mv0 mv0Var = this.b;
        switch (b) {
            case 0:
                yv0 yv0Var = mv0Var.e;
                cw0 cw0Var = yv0Var.R;
                if (cw0Var != null) {
                    yv0Var.h = false;
                    cw0Var.B(false, null);
                    break;
                }
                break;
            case 1:
                cw0 cw0Var2 = mv0Var.e.R;
                if (cw0Var2 != null) {
                    cw0Var2.G(!r2.canGoBack(), !r2.canGoForward());
                    break;
                }
                break;
            default:
                y01.u(mv0Var.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
        }
    }
}
