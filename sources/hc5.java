// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class hc5 extends m8 {
    public final /* synthetic */ ed5 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc5(ed5 ed5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = ed5Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ed5 ed5Var = this.o;
        if (ed5Var.Q4 != this) {
            return;
        }
        ed5Var.Q4 = null;
        AnimatorSet animatorSet = ed5Var.P4;
        if (animatorSet != null) {
            animatorSet.cancel();
            ed5Var.P4 = null;
        }
        ed5Var.N1.X = true;
        ed5Var.P4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(ed5Var.H4, fo.b, 0));
        ed5Var.P4.playTogether(arrayList);
        ed5Var.P4.setDuration(220L);
        ed5Var.P4.addListener(new ei2(this, (byte) 28));
        ed5Var.P4.start();
    }
}
