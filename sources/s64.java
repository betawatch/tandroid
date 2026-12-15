// default package

import android.animation.TimeInterpolator;
import android.app.Activity;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class s64 extends FrameLayout {
    public final r64 a;
    public final TransitionSet b;
    public boolean c;

    public s64(Activity activity) {
        super(activity);
        this.c = false;
        setWillNotDraw(false);
        r64 r64Var = new r64(activity);
        this.a = r64Var;
        addView(r64Var, l3f.e(52, 52, 5));
        TransitionSet transitionSet = new TransitionSet();
        this.b = transitionSet;
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new a6((byte) 1));
        transitionSet.setDuration(500L);
        transitionSet.setInterpolator((TimeInterpolator) f73.f);
    }

    public final void a(View.OnClickListener onClickListener, boolean z) {
        if (this.c) {
            return;
        }
        this.c = true;
        if (z) {
            TransitionManager.beginDelayedTransition(this, this.b);
        }
        r64 r64Var = this.a;
        r64Var.w = uv7.d4;
        r64Var.n = -1;
        r64Var.s = 0;
        r64Var.r = bm.M(8.0f);
        ViewGroup.LayoutParams layoutParams = r64Var.getLayoutParams();
        layoutParams.width = -1;
        r64Var.setLayoutParams(layoutParams);
        bm.g3(new a34(this, onClickListener, (byte) 6), 500L);
    }

    public r64 getEndCloseView() {
        return this.a;
    }
}
