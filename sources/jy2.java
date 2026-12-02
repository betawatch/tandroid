// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class jy2 extends m8 {
    public final /* synthetic */ ky2 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jy2(ky2 ky2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = ky2Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        oy2 oy2Var = this.o.a;
        oy2Var.k = null;
        oy2Var.K = false;
        if (oy2Var.R) {
            oy2Var.b();
        }
    }
}
