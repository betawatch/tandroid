// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class tk5 extends o8 {
    public final /* synthetic */ pl5 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tk5(pl5 pl5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = pl5Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        pl5 pl5Var = this.p;
        if (pl5Var.T4 != this) {
            return;
        }
        pl5Var.T4 = null;
        AnimatorSet animatorSet = pl5Var.S4;
        if (animatorSet != null) {
            animatorSet.cancel();
            pl5Var.S4 = null;
        }
        pl5Var.Q1.X = true;
        pl5Var.S4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(pl5Var.K4, sp.b, 0));
        pl5Var.S4.playTogether(arrayList);
        pl5Var.S4.setDuration(220L);
        pl5Var.S4.addListener(new jo4(this, (byte) 8));
        pl5Var.S4.start();
    }
}
