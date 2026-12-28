// default package

import android.webkit.WebView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class ax0 implements WebView.FindListener {
    public final /* synthetic */ cx0 a;

    public ax0(cx0 cx0Var) {
        this.a = cx0Var;
    }

    @Override // android.webkit.WebView.FindListener
    public final void onFindResultReceived(int i, int i2, boolean z) {
        cx0 cx0Var = this.a;
        cx0Var.K = i;
        cx0Var.L = i2;
        Runnable runnable = cx0Var.M;
        if (runnable != null) {
            runnable.run();
        }
    }
}
