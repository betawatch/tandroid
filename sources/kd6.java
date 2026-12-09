// default package

import android.widget.AbsListView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class kd6 implements AbsListView.OnScrollListener {
    public final /* synthetic */ ld6 a;

    public kd6(ld6 ld6Var) {
        this.a = ld6Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        ld6 ld6Var = this.a;
        jd6 jd6Var = ld6Var.H;
        mq mqVar = ld6Var.P;
        if (i != 1 || mqVar.getInputMethodMode() == 2 || mqVar.getContentView() == null) {
            return;
        }
        ld6Var.L.removeCallbacks(jd6Var);
        jd6Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
