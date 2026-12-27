// default package

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class eqe implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ float b;
    public final /* synthetic */ gqe c;

    public eqe(gqe gqeVar, float f, float f2) {
        this.c = gqeVar;
        this.a = f;
        this.b = f2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        gqe gqeVar = this.c;
        if (gqeVar.T) {
            gqeVar.Q = false;
            gqeVar.requestLayout();
            return false;
        }
        ValueAnimator valueAnimator = gqeVar.h0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(gqeVar.N, 0.0f);
        gqeVar.h0 = ofFloat;
        ofFloat.addUpdateListener(gqeVar.i0);
        gqeVar.h0.setDuration(300L);
        gqeVar.h0.start();
        float measuredWidth = this.a - ((gqeVar.getMeasuredWidth() - (gqeVar.getMeasuredWidth() * 0.23f)) / 2.0f);
        float measuredHeight = this.b - ((gqeVar.getMeasuredHeight() - (gqeVar.getMeasuredHeight() * 0.23f)) / 2.0f);
        gqeVar.getViewTreeObserver().removeOnPreDrawListener(this);
        gqeVar.setTranslationX(measuredWidth);
        gqeVar.setTranslationY(measuredHeight);
        gqeVar.setScaleX(0.23f);
        gqeVar.setScaleY(0.23f);
        gqeVar.animate().setListener(null).cancel();
        gqeVar.animate().setListener(new dqe(this, (byte) 0)).scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(300L).setStartDelay(0L).setInterpolator(d93.f).start();
        return false;
    }
}
