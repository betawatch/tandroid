// default package

import android.webkit.WebView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class tw0 implements WebView.FindListener {
    public final /* synthetic */ vw0 a;

    public tw0(vw0 vw0Var) {
        this.a = vw0Var;
    }

    @Override // android.webkit.WebView.FindListener
    public final void onFindResultReceived(int i, int i2, boolean z) {
        vw0 vw0Var = this.a;
        vw0Var.H = i;
        vw0Var.I = i2;
        Runnable runnable = vw0Var.J;
        if (runnable != null) {
            runnable.run();
        }
    }
}
