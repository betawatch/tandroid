// default package

import android.widget.AbsListView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class fc6 implements AbsListView.OnScrollListener {
    public final /* synthetic */ gc6 a;

    public fc6(gc6 gc6Var) {
        this.a = gc6Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        gc6 gc6Var = this.a;
        ec6 ec6Var = gc6Var.H;
        fq fqVar = gc6Var.P;
        if (i != 1 || fqVar.getInputMethodMode() == 2 || fqVar.getContentView() == null) {
            return;
        }
        gc6Var.L.removeCallbacks(ec6Var);
        ec6Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
