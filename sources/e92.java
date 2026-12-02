// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class e92 extends m8 {
    public final /* synthetic */ g92 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e92(g92 g92Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = g92Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ov1 ov1Var = this.o.H;
        if (ov1Var != null) {
            ov1Var.y6(false, true, 0.0f);
        }
    }
}
