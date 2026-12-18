// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class uj5 extends o8 {
    public final /* synthetic */ rk5 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uj5(rk5 rk5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = rk5Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        rk5 rk5Var = this.p;
        if (rk5Var.T4 != this) {
            return;
        }
        rk5Var.T4 = null;
        AnimatorSet animatorSet = rk5Var.S4;
        if (animatorSet != null) {
            animatorSet.cancel();
            rk5Var.S4 = null;
        }
        rk5Var.Q1.X = true;
        rk5Var.S4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(rk5Var.K4, uo.b, 0));
        rk5Var.S4.playTogether(arrayList);
        rk5Var.S4.setDuration(220L);
        rk5Var.S4.addListener(new g15(this, (byte) 6));
        rk5Var.S4.start();
    }
}
