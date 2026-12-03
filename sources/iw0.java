// default package

import android.webkit.WebView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
