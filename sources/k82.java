// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class k82 extends m8 {
    public final /* synthetic */ m82 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k82(m82 m82Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = m82Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        cv1 cv1Var = this.o.H;
        if (cv1Var != null) {
            cv1Var.x6(false, true, 0.0f);
        }
    }
}
