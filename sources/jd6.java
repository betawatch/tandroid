// default package

import android.widget.AbsListView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class jd6 implements AbsListView.OnScrollListener {
    public final /* synthetic */ kd6 a;

    public jd6(kd6 kd6Var) {
        this.a = kd6Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        kd6 kd6Var = this.a;
        id6 id6Var = kd6Var.H;
        mq mqVar = kd6Var.P;
        if (i != 1 || mqVar.getInputMethodMode() == 2 || mqVar.getContentView() == null) {
            return;
        }
        kd6Var.L.removeCallbacks(id6Var);
        id6Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
