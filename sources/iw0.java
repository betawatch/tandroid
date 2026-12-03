// default package

import android.webkit.WebView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class iw0 implements WebView.FindListener {
    public final /* synthetic */ kw0 a;

    public iw0(kw0 kw0Var) {
        this.a = kw0Var;
    }

    @Override // android.webkit.WebView.FindListener
    public final void onFindResultReceived(int i, int i2, boolean z) {
        kw0 kw0Var = this.a;
        kw0Var.H = i;
        kw0Var.I = i2;
        Runnable runnable = kw0Var.J;
        if (runnable != null) {
            runnable.run();
        }
    }
}
