// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class mb5 extends m8 {
    public final /* synthetic */ jc5 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mb5(jc5 jc5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = jc5Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        jc5 jc5Var = this.o;
        if (jc5Var.Q4 != this) {
            return;
        }
        jc5Var.Q4 = null;
        AnimatorSet animatorSet = jc5Var.P4;
        if (animatorSet != null) {
            animatorSet.cancel();
            jc5Var.P4 = null;
        }
        jc5Var.N1.X = true;
        jc5Var.P4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(jc5Var.H4, rn.b, 0));
        jc5Var.P4.playTogether(arrayList);
        jc5Var.P4.setDuration(220L);
        jc5Var.P4.addListener(new rh2(this, (byte) 28));
        jc5Var.P4.start();
    }
}
