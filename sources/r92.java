// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class r92 extends m8 {
    public final /* synthetic */ t92 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r92(t92 t92Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = t92Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        bw1 bw1Var = this.o.H;
        if (bw1Var != null) {
            bw1Var.y6(false, true, 0.0f);
        }
    }
}
