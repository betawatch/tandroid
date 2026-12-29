// default package

import android.webkit.WebView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class bx0 implements WebView.FindListener {
    public final /* synthetic */ dx0 a;

    public bx0(dx0 dx0Var) {
        this.a = dx0Var;
    }

    @Override // android.webkit.WebView.FindListener
    public final void onFindResultReceived(int i, int i2, boolean z) {
        dx0 dx0Var = this.a;
        dx0Var.K = i;
        dx0Var.L = i2;
        Runnable runnable = dx0Var.M;
        if (runnable != null) {
            runnable.run();
        }
    }
}
