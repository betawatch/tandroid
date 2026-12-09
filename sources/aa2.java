// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class aa2 extends o8 {
    public final /* synthetic */ ca2 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa2(ca2 ca2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = ca2Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        kw1 kw1Var = this.p.H;
        if (kw1Var != null) {
            kw1Var.y6(false, true, 0.0f);
        }
    }
}
