// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class s92 extends m8 {
    public final /* synthetic */ u92 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s92(u92 u92Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = u92Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        yv1 yv1Var = this.p.K;
        if (yv1Var != null) {
            yv1Var.F6(false, true, 0.0f);
        }
    }
}
