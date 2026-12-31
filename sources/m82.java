// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class m82 extends o8 {
    public final /* synthetic */ o82 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m82(o82 o82Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = o82Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        wu1 wu1Var = this.p.K;
        if (wu1Var != null) {
            wu1Var.F6(false, true, 0.0f);
        }
    }
}
