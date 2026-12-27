// default package

import android.widget.AbsListView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class pk6 implements AbsListView.OnScrollListener {
    public final /* synthetic */ qk6 a;

    public pk6(qk6 qk6Var) {
        this.a = qk6Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        qk6 qk6Var = this.a;
        ok6 ok6Var = qk6Var.K;
        mr mrVar = qk6Var.S;
        if (i != 1 || mrVar.getInputMethodMode() == 2 || mrVar.getContentView() == null) {
            return;
        }
        qk6Var.O.removeCallbacks(ok6Var);
        ok6Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
