// default package

import android.animation.TimeInterpolator;
import android.app.Activity;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class oa4 extends FrameLayout {
    public final na4 a;
    public final TransitionSet b;
    public boolean c;

    public oa4(Activity activity) {
        super(activity);
        this.c = false;
        setWillNotDraw(false);
        na4 na4Var = new na4(activity);
        this.a = na4Var;
        addView(na4Var, hyg.e(52, 52, 5));
        TransitionSet transitionSet = new TransitionSet();
        this.b = transitionSet;
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new a6((byte) 1));
        transitionSet.setDuration(500L);
        transitionSet.setInterpolator((TimeInterpolator) c93.f);
    }

    public final void a(View.OnClickListener onClickListener, boolean z) {
        if (this.c) {
            return;
        }
        this.c = true;
        if (z) {
            TransitionManager.beginDelayedTransition(this, this.b);
        }
        na4 na4Var = this.a;
        na4Var.w = q28.d4;
        na4Var.n = -1;
        na4Var.s = 0;
        na4Var.r = an.M(8.0f);
        ViewGroup.LayoutParams layoutParams = na4Var.getLayoutParams();
        layoutParams.width = -1;
        na4Var.setLayoutParams(layoutParams);
        an.i3(new d34(this, onClickListener, (byte) 9), 500L);
    }

    public na4 getEndCloseView() {
        return this.a;
    }
}
