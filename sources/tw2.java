// default package

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class tw2 extends m8 {
    public final /* synthetic */ ww2 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tw2(ww2 ww2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = ww2Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ax2 ax2Var = this.o.a;
        ax2Var.k = null;
        ax2Var.K = false;
        if (ax2Var.R) {
            ax2Var.b();
        }
        View view = ax2Var.h;
        if (view != null) {
            if (view instanceof m5b) {
                ((m5b) view).setScaled(false);
            } else if (view instanceof j5b) {
                ((j5b) view).setScaled(false);
            } else if (view instanceof ex2) {
                ((ex2) view).setScaled(false);
            }
            ax2Var.h = null;
        }
    }
}
