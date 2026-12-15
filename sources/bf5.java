// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class bf5 extends o8 {
    public final /* synthetic */ xf5 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bf5(xf5 xf5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = xf5Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        xf5 xf5Var = this.p;
        if (xf5Var.Q4 != this) {
            return;
        }
        xf5Var.Q4 = null;
        AnimatorSet animatorSet = xf5Var.P4;
        if (animatorSet != null) {
            animatorSet.cancel();
            xf5Var.P4 = null;
        }
        xf5Var.N1.X = true;
        xf5Var.P4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(xf5Var.H4, to.b, 0));
        xf5Var.P4.playTogether(arrayList);
        xf5Var.P4.setDuration(220L);
        xf5Var.P4.addListener(new sx4(this, (byte) 5));
        xf5Var.P4.start();
    }
}
