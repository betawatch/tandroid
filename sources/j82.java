// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class j82 extends m8 {
    public final /* synthetic */ l82 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j82(l82 l82Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = l82Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        cv1 cv1Var = this.o.H;
        if (cv1Var != null) {
            cv1Var.x6(false, true, 0.0f);
        }
    }
}
