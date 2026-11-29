// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class g92 extends m8 {
    public final /* synthetic */ i92 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g92(i92 i92Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = i92Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        zv1 zv1Var = this.o.H;
        if (zv1Var != null) {
            zv1Var.y6(false, true, 0.0f);
        }
    }
}
