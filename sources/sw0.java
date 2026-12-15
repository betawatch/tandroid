// default package

import android.webkit.WebView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
