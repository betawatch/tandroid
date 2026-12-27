// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class b13 extends o8 {
    public final /* synthetic */ d13 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b13(d13 d13Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = d13Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        h13 h13Var = this.p.a;
        h13Var.k = null;
        h13Var.K = false;
        if (h13Var.R) {
            h13Var.b();
        }
    }
}
