// default package

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ry2 extends o8 {
    public final /* synthetic */ uy2 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ry2(uy2 uy2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = uy2Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        yy2 yy2Var = this.p.a;
        yy2Var.k = null;
        yy2Var.K = false;
        if (yy2Var.R) {
            yy2Var.b();
        }
        View view = yy2Var.h;
        if (view != null) {
            if (view instanceof ibb) {
                ((ibb) view).setScaled(false);
            } else if (view instanceof fbb) {
                ((fbb) view).setScaled(false);
            } else if (view instanceof cz2) {
                ((cz2) view).setScaled(false);
            }
            yy2Var.h = null;
        }
    }
}
