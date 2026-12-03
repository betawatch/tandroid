// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class s92 extends m8 {
    public final /* synthetic */ u92 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s92(u92 u92Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = u92Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        cw1 cw1Var = this.o.H;
        if (cw1Var != null) {
            cw1Var.y6(false, true, 0.0f);
        }
    }
}
