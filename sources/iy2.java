// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class iy2 extends m8 {
    public final /* synthetic */ jy2 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iy2(jy2 jy2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = jy2Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        my2 my2Var = this.p.a;
        my2Var.k = null;
        my2Var.K = false;
        if (my2Var.R) {
            my2Var.b();
        }
    }
}
