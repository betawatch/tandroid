// default package

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bz2 extends o8 {
    public final /* synthetic */ ez2 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bz2(ez2 ez2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = ez2Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        iz2 iz2Var = this.p.a;
        iz2Var.k = null;
        iz2Var.K = false;
        if (iz2Var.R) {
            iz2Var.b();
        }
        View view = iz2Var.h;
        if (view != null) {
            if (view instanceof rcb) {
                ((rcb) view).setScaled(false);
            } else if (view instanceof ocb) {
                ((ocb) view).setScaled(false);
            } else if (view instanceof mz2) {
                ((mz2) view).setScaled(false);
            }
            iz2Var.h = null;
        }
    }
}
