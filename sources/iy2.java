// default package

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class iy2 extends m8 {
    public final /* synthetic */ ly2 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iy2(ly2 ly2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = ly2Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        py2 py2Var = this.o.a;
        py2Var.k = null;
        py2Var.K = false;
        if (py2Var.R) {
            py2Var.b();
        }
        View view = py2Var.h;
        if (view != null) {
            if (view instanceof r8b) {
                ((r8b) view).setScaled(false);
            } else if (view instanceof o8b) {
                ((o8b) view).setScaled(false);
            } else if (view instanceof ty2) {
                ((ty2) view).setScaled(false);
            }
            py2Var.h = null;
        }
    }
}
