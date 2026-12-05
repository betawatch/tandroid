// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class r92 extends n8 {
    public final /* synthetic */ t92 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r92(t92 t92Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = t92Var;
    }

    @Override // n8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        bw1 bw1Var = this.p.H;
        if (bw1Var != null) {
            bw1Var.y6(false, true, 0.0f);
        }
    }
}
