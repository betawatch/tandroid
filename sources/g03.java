// default package

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class g03 extends o8 {
    public final /* synthetic */ j03 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g03(j03 j03Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = j03Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        n03 n03Var = this.p.a;
        n03Var.k = null;
        n03Var.K = false;
        if (n03Var.R) {
            n03Var.b();
        }
        View view = n03Var.h;
        if (view != null) {
            if (view instanceof pkb) {
                ((pkb) view).setScaled(false);
            } else if (view instanceof mkb) {
                ((mkb) view).setScaled(false);
            } else if (view instanceof r03) {
                ((r03) view).setScaled(false);
            }
            n03Var.h = null;
        }
    }
}
