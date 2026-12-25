// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ac2 extends o8 {
    public final /* synthetic */ cc2 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac2(cc2 cc2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = cc2Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        wx1 wx1Var = this.p.K;
        if (wx1Var != null) {
            wx1Var.E6(false, true, 0.0f);
        }
    }
}
