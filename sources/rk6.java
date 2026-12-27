// default package

import android.widget.AbsListView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class rk6 implements AbsListView.OnScrollListener {
    public final /* synthetic */ sk6 a;

    public rk6(sk6 sk6Var) {
        this.a = sk6Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        sk6 sk6Var = this.a;
        qk6 qk6Var = sk6Var.K;
        mr mrVar = sk6Var.S;
        if (i != 1 || mrVar.getInputMethodMode() == 2 || mrVar.getContentView() == null) {
            return;
        }
        sk6Var.O.removeCallbacks(qk6Var);
        qk6Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
