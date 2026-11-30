// default package

import android.widget.AbsListView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class u86 implements AbsListView.OnScrollListener {
    public final /* synthetic */ v86 a;

    public u86(v86 v86Var) {
        this.a = v86Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        v86 v86Var = this.a;
        t86 t86Var = v86Var.H;
        np npVar = v86Var.P;
        if (i != 1 || npVar.getInputMethodMode() == 2 || npVar.getContentView() == null) {
            return;
        }
        v86Var.L.removeCallbacks(t86Var);
        t86Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
