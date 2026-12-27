// default package

import android.webkit.WebView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ay0 implements WebView.FindListener {
    public final /* synthetic */ cy0 a;

    public ay0(cy0 cy0Var) {
        this.a = cy0Var;
    }

    @Override // android.webkit.WebView.FindListener
    public final void onFindResultReceived(int i, int i2, boolean z) {
        cy0 cy0Var = this.a;
        cy0Var.K = i;
        cy0Var.L = i2;
        Runnable runnable = cy0Var.M;
        if (runnable != null) {
            runnable.run();
        }
    }
}
