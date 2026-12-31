// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class uw2 extends o8 {
    public final /* synthetic */ ww2 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uw2(ww2 ww2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = ww2Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        zw2 zw2Var = this.p.a;
        zw2Var.k = null;
        zw2Var.K = false;
        if (zw2Var.R) {
            zw2Var.b();
        }
    }
}
