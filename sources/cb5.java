// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cb5 extends o8 {
    public final /* synthetic */ vb5 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb5(vb5 vb5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = vb5Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        vb5 vb5Var = this.p;
        if (vb5Var.T4 != this) {
            return;
        }
        vb5Var.T4 = null;
        AnimatorSet animatorSet = vb5Var.S4;
        if (animatorSet != null) {
            animatorSet.cancel();
            vb5Var.S4 = null;
        }
        vb5Var.Q1.X = true;
        vb5Var.S4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(vb5Var.K4, hp.b, 0));
        vb5Var.S4.playTogether(arrayList);
        vb5Var.S4.setDuration(220L);
        vb5Var.S4.addListener(new xe4(this, (byte) 9));
        vb5Var.S4.start();
    }
}
