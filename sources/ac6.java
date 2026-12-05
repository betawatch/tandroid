// default package

import android.widget.AbsListView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ac6 implements AbsListView.OnScrollListener {
    public final /* synthetic */ bc6 a;

    public ac6(bc6 bc6Var) {
        this.a = bc6Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        bc6 bc6Var = this.a;
        zb6 zb6Var = bc6Var.H;
        aq aqVar = bc6Var.P;
        if (i != 1 || aqVar.getInputMethodMode() == 2 || aqVar.getContentView() == null) {
            return;
        }
        bc6Var.L.removeCallbacks(zb6Var);
        zb6Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
