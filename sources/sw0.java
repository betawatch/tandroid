// default package

import android.webkit.WebView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
