// default package

import android.widget.AbsListView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class qb6 implements AbsListView.OnScrollListener {
    public final /* synthetic */ rb6 a;

    public qb6(rb6 rb6Var) {
        this.a = rb6Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        rb6 rb6Var = this.a;
        pb6 pb6Var = rb6Var.H;
        aq aqVar = rb6Var.P;
        if (i != 1 || aqVar.getInputMethodMode() == 2 || aqVar.getContentView() == null) {
            return;
        }
        rb6Var.L.removeCallbacks(pb6Var);
        pb6Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
