// default package

import android.widget.AbsListView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class fe6 implements AbsListView.OnScrollListener {
    public final /* synthetic */ ge6 a;

    public fe6(ge6 ge6Var) {
        this.a = ge6Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        ge6 ge6Var = this.a;
        ee6 ee6Var = ge6Var.H;
        nq nqVar = ge6Var.P;
        if (i != 1 || nqVar.getInputMethodMode() == 2 || nqVar.getContentView() == null) {
            return;
        }
        ge6Var.L.removeCallbacks(ee6Var);
        ee6Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
