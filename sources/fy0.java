// default package

import android.webkit.WebView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class fy0 implements WebView.FindListener {
    public final /* synthetic */ hy0 a;

    public fy0(hy0 hy0Var) {
        this.a = hy0Var;
    }

    @Override // android.webkit.WebView.FindListener
    public final void onFindResultReceived(int i, int i2, boolean z) {
        hy0 hy0Var = this.a;
        hy0Var.K = i;
        hy0Var.L = i2;
        Runnable runnable = hy0Var.M;
        if (runnable != null) {
            runnable.run();
        }
    }
}
