// default package

import android.widget.AbsListView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class p96 implements AbsListView.OnScrollListener {
    public final /* synthetic */ q96 a;

    public p96(q96 q96Var) {
        this.a = q96Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        q96 q96Var = this.a;
        o96 o96Var = q96Var.H;
        nq nqVar = q96Var.P;
        if (i != 1 || nqVar.getInputMethodMode() == 2 || nqVar.getContentView() == null) {
            return;
        }
        q96Var.L.removeCallbacks(o96Var);
        o96Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
