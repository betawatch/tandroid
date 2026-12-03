// default package

import android.widget.AbsListView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ob6 implements AbsListView.OnScrollListener {
    public final /* synthetic */ pb6 a;

    public ob6(pb6 pb6Var) {
        this.a = pb6Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        pb6 pb6Var = this.a;
        nb6 nb6Var = pb6Var.H;
        zp zpVar = pb6Var.P;
        if (i != 1 || zpVar.getInputMethodMode() == 2 || zpVar.getContentView() == null) {
            return;
        }
        pb6Var.L.removeCallbacks(nb6Var);
        nb6Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
