// default package

import android.webkit.WebView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ey0 implements WebView.FindListener {
    public final /* synthetic */ gy0 a;

    public ey0(gy0 gy0Var) {
        this.a = gy0Var;
    }

    @Override // android.webkit.WebView.FindListener
    public final void onFindResultReceived(int i, int i2, boolean z) {
        gy0 gy0Var = this.a;
        gy0Var.K = i;
        gy0Var.L = i2;
        Runnable runnable = gy0Var.M;
        if (runnable != null) {
            runnable.run();
        }
    }
}
