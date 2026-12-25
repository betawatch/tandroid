// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class h13 extends o8 {
    public final /* synthetic */ j13 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h13(j13 j13Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = j13Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        n13 n13Var = this.p.a;
        n13Var.k = null;
        n13Var.K = false;
        if (n13Var.R) {
            n13Var.b();
        }
    }
}
