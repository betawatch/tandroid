// default package

import android.animation.TimeInterpolator;
import android.app.Activity;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class b64 extends FrameLayout {
    public final a64 a;
    public final TransitionSet b;
    public boolean c;

    public b64(Activity activity) {
        super(activity);
        this.c = false;
        setWillNotDraw(false);
        a64 a64Var = new a64(activity);
        this.a = a64Var;
        addView(a64Var, b1f.e(52, 52, 5));
        TransitionSet transitionSet = new TransitionSet();
        this.b = transitionSet;
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new a6((byte) 1));
        transitionSet.setDuration(500L);
        transitionSet.setInterpolator((TimeInterpolator) r63.f);
    }

    public final void a(View.OnClickListener onClickListener, boolean z) {
        if (this.c) {
            return;
        }
        this.c = true;
        if (z) {
            TransitionManager.beginDelayedTransition(this, this.b);
        }
        a64 a64Var = this.a;
        a64Var.w = ru7.d4;
        a64Var.n = -1;
        a64Var.s = 0;
        a64Var.r = am.M(8.0f);
        ViewGroup.LayoutParams layoutParams = a64Var.getLayoutParams();
        layoutParams.width = -1;
        a64Var.setLayoutParams(layoutParams);
        am.g3(new g04(this, onClickListener, (byte) 8), 500L);
    }

    public a64 getEndCloseView() {
        return this.a;
    }
}
