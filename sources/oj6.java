// default package

import android.widget.AbsListView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class oj6 implements AbsListView.OnScrollListener {
    public final /* synthetic */ pj6 a;

    public oj6(pj6 pj6Var) {
        this.a = pj6Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        pj6 pj6Var = this.a;
        nj6 nj6Var = pj6Var.K;
        oq oqVar = pj6Var.S;
        if (i != 1 || oqVar.getInputMethodMode() == 2 || oqVar.getContentView() == null) {
            return;
        }
        pj6Var.O.removeCallbacks(nj6Var);
        nj6Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
