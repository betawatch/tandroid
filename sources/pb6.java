// default package

import android.widget.AbsListView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class pb6 implements AbsListView.OnScrollListener {
    public final /* synthetic */ qb6 a;

    public pb6(qb6 qb6Var) {
        this.a = qb6Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        qb6 qb6Var = this.a;
        ob6 ob6Var = qb6Var.H;
        zp zpVar = qb6Var.P;
        if (i != 1 || zpVar.getInputMethodMode() == 2 || zpVar.getContentView() == null) {
            return;
        }
        qb6Var.L.removeCallbacks(ob6Var);
        ob6Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
