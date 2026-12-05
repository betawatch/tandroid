// default package

import android.webkit.WebView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class jw0 implements WebView.FindListener {
    public final /* synthetic */ lw0 a;

    public jw0(lw0 lw0Var) {
        this.a = lw0Var;
    }

    @Override // android.webkit.WebView.FindListener
    public final void onFindResultReceived(int i, int i2, boolean z) {
        lw0 lw0Var = this.a;
        lw0Var.H = i;
        lw0Var.I = i2;
        Runnable runnable = lw0Var.J;
        if (runnable != null) {
            runnable.run();
        }
    }
}
