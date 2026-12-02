// default package

import android.webkit.WebView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
