// default package

import android.widget.AbsListView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class me6 implements AbsListView.OnScrollListener {
    public final /* synthetic */ ne6 a;

    public me6(ne6 ne6Var) {
        this.a = ne6Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        ne6 ne6Var = this.a;
        le6 le6Var = ne6Var.K;
        zq zqVar = ne6Var.S;
        if (i != 1 || zqVar.getInputMethodMode() == 2 || zqVar.getContentView() == null) {
            return;
        }
        ne6Var.O.removeCallbacks(le6Var);
        le6Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
