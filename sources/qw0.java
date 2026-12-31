// default package

import android.webkit.WebView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class qw0 implements WebView.FindListener {
    public final /* synthetic */ sw0 a;

    public qw0(sw0 sw0Var) {
        this.a = sw0Var;
    }

    @Override // android.webkit.WebView.FindListener
    public final void onFindResultReceived(int i, int i2, boolean z) {
        sw0 sw0Var = this.a;
        sw0Var.K = i;
        sw0Var.L = i2;
        Runnable runnable = sw0Var.M;
        if (runnable != null) {
            runnable.run();
        }
    }
}
