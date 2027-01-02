// default package

import android.animation.TimeInterpolator;
import android.app.Activity;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class k34 extends FrameLayout {
    public final j34 a;
    public final TransitionSet b;
    public boolean c;

    public k34(Activity activity) {
        super(activity);
        this.c = false;
        setWillNotDraw(false);
        j34 j34Var = new j34(activity);
        this.a = j34Var;
        addView(j34Var, f2i.e(52, 52, 5));
        TransitionSet transitionSet = new TransitionSet();
        this.b = transitionSet;
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new b6((byte) 1));
        transitionSet.setDuration(500L);
        transitionSet.setInterpolator((TimeInterpolator) q33.f);
    }

    public final void a(View.OnClickListener onClickListener, boolean z) {
        if (this.c) {
            return;
        }
        this.c = true;
        if (z) {
            TransitionManager.beginDelayedTransition(this, this.b);
        }
        j34 j34Var = this.a;
        j34Var.w = jq7.d4;
        j34Var.n = -1;
        j34Var.s = 0;
        j34Var.r = pm.M(8.0f);
        ViewGroup.LayoutParams layoutParams = j34Var.getLayoutParams();
        layoutParams.width = -1;
        j34Var.setLayoutParams(layoutParams);
        pm.i3(new yw3(this, onClickListener, (byte) 9), 500L);
    }

    public j34 getEndCloseView() {
        return this.a;
    }
}
