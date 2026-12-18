// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bb2 extends o8 {
    public final /* synthetic */ db2 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb2(db2 db2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = db2Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        zw1 zw1Var = this.p.K;
        if (zw1Var != null) {
            zw1Var.E6(false, true, 0.0f);
        }
    }
}
