// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rk5 extends o8 {
    public final /* synthetic */ nl5 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rk5(nl5 nl5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = nl5Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        nl5 nl5Var = this.p;
        if (nl5Var.T4 != this) {
            return;
        }
        nl5Var.T4 = null;
        AnimatorSet animatorSet = nl5Var.S4;
        if (animatorSet != null) {
            animatorSet.cancel();
            nl5Var.S4 = null;
        }
        nl5Var.Q1.X = true;
        nl5Var.S4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(nl5Var.K4, sp.b, 0));
        nl5Var.S4.playTogether(arrayList);
        nl5Var.S4.setDuration(220L);
        nl5Var.S4.addListener(new io4(this, (byte) 8));
        nl5Var.S4.start();
    }
}
