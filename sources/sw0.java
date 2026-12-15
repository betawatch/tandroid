// default package

import android.webkit.WebView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class sw0 implements WebView.FindListener {
    public final /* synthetic */ uw0 a;

    public sw0(uw0 uw0Var) {
        this.a = uw0Var;
    }

    @Override // android.webkit.WebView.FindListener
    public final void onFindResultReceived(int i, int i2, boolean z) {
        uw0 uw0Var = this.a;
        uw0Var.H = i;
        uw0Var.I = i2;
        Runnable runnable = uw0Var.J;
        if (runnable != null) {
            runnable.run();
        }
    }
}
