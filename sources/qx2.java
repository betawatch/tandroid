// default package

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qx2 extends m8 {
    public final /* synthetic */ tx2 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx2(tx2 tx2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = tx2Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        xx2 xx2Var = this.o.a;
        xx2Var.k = null;
        xx2Var.K = false;
        if (xx2Var.R) {
            xx2Var.b();
        }
        View view = xx2Var.h;
        if (view != null) {
            if (view instanceof t5b) {
                ((t5b) view).setScaled(false);
            } else if (view instanceof q5b) {
                ((q5b) view).setScaled(false);
            } else if (view instanceof by2) {
                ((by2) view).setScaled(false);
            }
            xx2Var.h = null;
        }
    }
}
