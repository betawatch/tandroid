// default package

import android.widget.AbsListView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ke6 implements AbsListView.OnScrollListener {
    public final /* synthetic */ le6 a;

    public ke6(le6 le6Var) {
        this.a = le6Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        le6 le6Var = this.a;
        je6 je6Var = le6Var.H;
        nq nqVar = le6Var.P;
        if (i != 1 || nqVar.getInputMethodMode() == 2 || nqVar.getContentView() == null) {
            return;
        }
        le6Var.L.removeCallbacks(je6Var);
        je6Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
