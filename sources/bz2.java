// default package

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
            if (view instanceof xcb) {
                ((xcb) view).setScaled(false);
            } else if (view instanceof ucb) {
                ((ucb) view).setScaled(false);
            } else if (view instanceof mz2) {
                ((mz2) view).setScaled(false);
            }
            iz2Var.h = null;
        }
    }
}
