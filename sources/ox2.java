// default package

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
            if (view instanceof y7b) {
                ((y7b) view).setScaled(false);
            } else if (view instanceof v7b) {
                ((v7b) view).setScaled(false);
            } else if (view instanceof zx2) {
                ((zx2) view).setScaled(false);
            }
            vx2Var.h = null;
        }
    }
}
