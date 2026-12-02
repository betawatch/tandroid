// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class qx2 extends m8 {
    public final /* synthetic */ rx2 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx2(rx2 rx2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = rx2Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        vx2 vx2Var = this.o.a;
        vx2Var.k = null;
        vx2Var.K = false;
        if (vx2Var.R) {
            vx2Var.b();
        }
    }
}
