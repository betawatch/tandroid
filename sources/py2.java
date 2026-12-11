// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class py2 extends o8 {
    public final /* synthetic */ ry2 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public py2(ry2 ry2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = ry2Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        vy2 vy2Var = this.p.a;
        vy2Var.k = null;
        vy2Var.K = false;
        if (vy2Var.R) {
            vy2Var.b();
        }
    }
}
