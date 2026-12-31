// default package

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tw2 extends o8 {
    public final /* synthetic */ ww2 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tw2(ww2 ww2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = ww2Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        zw2 zw2Var = this.p.a;
        zw2Var.k = null;
        zw2Var.K = false;
        if (zw2Var.R) {
            zw2Var.b();
        }
        View view = zw2Var.h;
        if (view != null) {
            if (view instanceof p5b) {
                ((p5b) view).setScaled(false);
            } else if (view instanceof m5b) {
                ((m5b) view).setScaled(false);
            } else if (view instanceof dx2) {
                ((dx2) view).setScaled(false);
            }
            zw2Var.h = null;
        }
    }
}
