// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ub2 extends o8 {
    public final /* synthetic */ wb2 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ub2(wb2 wb2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = wb2Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        rx1 rx1Var = this.p.K;
        if (rx1Var != null) {
            rx1Var.F6(false, true, 0.0f);
        }
    }
}
