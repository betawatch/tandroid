// default package

import android.widget.AbsListView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ie6 implements AbsListView.OnScrollListener {
    public final /* synthetic */ je6 a;

    public ie6(je6 je6Var) {
        this.a = je6Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        je6 je6Var = this.a;
        he6 he6Var = je6Var.H;
        nq nqVar = je6Var.P;
        if (i != 1 || nqVar.getInputMethodMode() == 2 || nqVar.getContentView() == null) {
            return;
        }
        je6Var.L.removeCallbacks(he6Var);
        he6Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
