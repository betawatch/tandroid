// default package

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class hy2 extends m8 {
    public final /* synthetic */ ky2 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hy2(ky2 ky2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = ky2Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        oy2 oy2Var = this.o.a;
        oy2Var.k = null;
        oy2Var.K = false;
        if (oy2Var.R) {
            oy2Var.b();
        }
        View view = oy2Var.h;
        if (view != null) {
            if (view instanceof q8b) {
                ((q8b) view).setScaled(false);
            } else if (view instanceof n8b) {
                ((n8b) view).setScaled(false);
            } else if (view instanceof sy2) {
                ((sy2) view).setScaled(false);
            }
            oy2Var.h = null;
        }
    }
}
