// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class pa5 extends m8 {
    public final /* synthetic */ lb5 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pa5(lb5 lb5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = lb5Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        lb5 lb5Var = this.o;
        if (lb5Var.U4 != this) {
            return;
        }
        lb5Var.U4 = null;
        AnimatorSet animatorSet = lb5Var.T4;
        if (animatorSet != null) {
            animatorSet.cancel();
            lb5Var.T4 = null;
        }
        lb5Var.R1.X = true;
        lb5Var.T4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(lb5Var.L4, sn.b, 0));
        lb5Var.T4.playTogether(arrayList);
        lb5Var.T4.setDuration(220L);
        lb5Var.T4.addListener(new mn2(this, (byte) 26));
        lb5Var.T4.start();
    }
}
