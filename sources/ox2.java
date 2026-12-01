// default package

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ox2 extends m8 {
    public final /* synthetic */ rx2 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ox2(rx2 rx2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = rx2Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        vx2 vx2Var = this.o.a;
        vx2Var.k = null;
        vx2Var.K = false;
        if (vx2Var.R) {
            vx2Var.b();
        }
        View view = vx2Var.h;
        if (view != null) {
            if (view instanceof x7b) {
                ((x7b) view).setScaled(false);
            } else if (view instanceof u7b) {
                ((u7b) view).setScaled(false);
            } else if (view instanceof zx2) {
                ((zx2) view).setScaled(false);
            }
            vx2Var.h = null;
        }
    }
}
