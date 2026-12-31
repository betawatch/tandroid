// default package

import android.widget.AbsListView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class cb6 implements AbsListView.OnScrollListener {
    public final /* synthetic */ db6 a;

    public cb6(db6 db6Var) {
        this.a = db6Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        db6 db6Var = this.a;
        bb6 bb6Var = db6Var.K;
        br brVar = db6Var.S;
        if (i != 1 || brVar.getInputMethodMode() == 2 || brVar.getContentView() == null) {
            return;
        }
        db6Var.O.removeCallbacks(bb6Var);
        bb6Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
