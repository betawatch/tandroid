// default package

import android.webkit.WebView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class gx0 implements WebView.FindListener {
    public final /* synthetic */ ix0 a;

    public gx0(ix0 ix0Var) {
        this.a = ix0Var;
    }

    @Override // android.webkit.WebView.FindListener
    public final void onFindResultReceived(int i, int i2, boolean z) {
        ix0 ix0Var = this.a;
        ix0Var.K = i;
        ix0Var.L = i2;
        Runnable runnable = ix0Var.M;
        if (runnable != null) {
            runnable.run();
        }
    }
}
