// default package

import android.webkit.WebView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class lv0 implements WebView.FindListener {
    public final /* synthetic */ nv0 a;

    public lv0(nv0 nv0Var) {
        this.a = nv0Var;
    }

    @Override // android.webkit.WebView.FindListener
    public final void onFindResultReceived(int i, int i2, boolean z) {
        nv0 nv0Var = this.a;
        nv0Var.H = i;
        nv0Var.I = i2;
        Runnable runnable = nv0Var.J;
        if (runnable != null) {
            runnable.run();
        }
    }
}
