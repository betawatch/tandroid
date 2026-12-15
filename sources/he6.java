// default package

import android.widget.AbsListView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class he6 implements AbsListView.OnScrollListener {
    public final /* synthetic */ ie6 a;

    public he6(ie6 ie6Var) {
        this.a = ie6Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        ie6 ie6Var = this.a;
        ge6 ge6Var = ie6Var.H;
        nq nqVar = ie6Var.P;
        if (i != 1 || nqVar.getInputMethodMode() == 2 || nqVar.getContentView() == null) {
            return;
        }
        ie6Var.L.removeCallbacks(ge6Var);
        ge6Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
