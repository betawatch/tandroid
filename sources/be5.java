// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class be5 extends o8 {
    public final /* synthetic */ xe5 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public be5(xe5 xe5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = xe5Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        xe5 xe5Var = this.p;
        if (xe5Var.Q4 != this) {
            return;
        }
        xe5Var.Q4 = null;
        AnimatorSet animatorSet = xe5Var.P4;
        if (animatorSet != null) {
            animatorSet.cancel();
            xe5Var.P4 = null;
        }
        xe5Var.N1.X = true;
        xe5Var.P4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(xe5Var.H4, so.b, 0));
        xe5Var.P4.playTogether(arrayList);
        xe5Var.P4.setDuration(220L);
        xe5Var.P4.addListener(new ax4(this, (byte) 4));
        xe5Var.P4.start();
    }
}
