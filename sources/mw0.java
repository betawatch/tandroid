// default package

import android.webkit.WebView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class mw0 implements WebView.FindListener {
    public final /* synthetic */ ow0 a;

    public mw0(ow0 ow0Var) {
        this.a = ow0Var;
    }

    @Override // android.webkit.WebView.FindListener
    public final void onFindResultReceived(int i, int i2, boolean z) {
        ow0 ow0Var = this.a;
        ow0Var.K = i;
        ow0Var.L = i2;
        Runnable runnable = ow0Var.M;
        if (runnable != null) {
            runnable.run();
        }
    }
}
