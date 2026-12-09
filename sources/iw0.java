// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class iw0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jw0 b;

    public /* synthetic */ iw0(jw0 jw0Var, byte b) {
        this.a = b;
        this.b = jw0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jw0 jw0Var = this.b;
        switch (b) {
            case 0:
                vw0 vw0Var = jw0Var.e;
                zw0 zw0Var = vw0Var.R;
                if (zw0Var != null) {
                    vw0Var.h = false;
                    zw0Var.B(false, null);
                    break;
                }
                break;
            case 1:
                zw0 zw0Var2 = jw0Var.e.R;
                if (zw0Var2 != null) {
                    zw0Var2.G(!r2.canGoBack(), !r2.canGoForward());
                    break;
                }
                break;
            default:
                v11.u(jw0Var.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
        }
    }
}
