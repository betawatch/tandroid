// default package

import android.webkit.WebView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
