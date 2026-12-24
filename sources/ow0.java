// default package

import android.webkit.WebView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class ow0 implements WebView.FindListener {
    public final /* synthetic */ qw0 a;

    public ow0(qw0 qw0Var) {
        this.a = qw0Var;
    }

    @Override // android.webkit.WebView.FindListener
    public final void onFindResultReceived(int i, int i2, boolean z) {
        qw0 qw0Var = this.a;
        qw0Var.H = i;
        qw0Var.I = i2;
        Runnable runnable = qw0Var.J;
        if (runnable != null) {
            runnable.run();
        }
    }
}
