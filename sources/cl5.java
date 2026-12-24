// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cl5 extends o8 {
    public final /* synthetic */ yl5 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cl5(yl5 yl5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = yl5Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        yl5 yl5Var = this.p;
        if (yl5Var.T4 != this) {
            return;
        }
        yl5Var.T4 = null;
        AnimatorSet animatorSet = yl5Var.S4;
        if (animatorSet != null) {
            animatorSet.cancel();
            yl5Var.S4 = null;
        }
        yl5Var.Q1.X = true;
        yl5Var.S4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(yl5Var.K4, up.b, 0));
        yl5Var.S4.playTogether(arrayList);
        yl5Var.S4.setDuration(220L);
        yl5Var.S4.addListener(new so4(this, (byte) 8));
        yl5Var.S4.start();
    }
}
