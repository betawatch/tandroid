// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ny2 extends o8 {
    public final /* synthetic */ py2 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ny2(py2 py2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = py2Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ty2 ty2Var = this.p.a;
        ty2Var.k = null;
        ty2Var.K = false;
        if (ty2Var.R) {
            ty2Var.b();
        }
    }
}
