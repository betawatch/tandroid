// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class mf5 extends o8 {
    public final /* synthetic */ jg5 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mf5(jg5 jg5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = jg5Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        jg5 jg5Var = this.p;
        if (jg5Var.Q4 != this) {
            return;
        }
        jg5Var.Q4 = null;
        AnimatorSet animatorSet = jg5Var.P4;
        if (animatorSet != null) {
            animatorSet.cancel();
            jg5Var.P4 = null;
        }
        jg5Var.N1.X = true;
        jg5Var.P4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(jg5Var.H4, to.b, 0));
        jg5Var.P4.playTogether(arrayList);
        jg5Var.P4.setDuration(220L);
        jg5Var.P4.addListener(new xx4(this, (byte) 5));
        jg5Var.P4.start();
    }
}
