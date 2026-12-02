// default package

import android.widget.AbsListView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
