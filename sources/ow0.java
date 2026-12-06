// default package

import android.webkit.WebView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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
