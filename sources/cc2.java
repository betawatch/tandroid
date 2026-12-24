// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cc2 extends o8 {
    public final /* synthetic */ ec2 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc2(ec2 ec2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = ec2Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        yx1 yx1Var = this.p.K;
        if (yx1Var != null) {
            yx1Var.E6(false, true, 0.0f);
        }
    }
}
