// default package

import android.widget.AbsListView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class qe6 implements AbsListView.OnScrollListener {
    public final /* synthetic */ re6 a;

    public qe6(re6 re6Var) {
        this.a = re6Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        re6 re6Var = this.a;
        pe6 pe6Var = re6Var.K;
        zq zqVar = re6Var.S;
        if (i != 1 || zqVar.getInputMethodMode() == 2 || zqVar.getContentView() == null) {
            return;
        }
        re6Var.O.removeCallbacks(pe6Var);
        pe6Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
