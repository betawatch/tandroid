// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tb2 extends o8 {
    public final /* synthetic */ vb2 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb2(vb2 vb2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = vb2Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        qx1 qx1Var = this.p.K;
        if (qx1Var != null) {
            qx1Var.F6(false, true, 0.0f);
        }
    }
}
