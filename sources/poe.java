// default package

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class poe implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ float b;
    public final /* synthetic */ roe c;

    public poe(roe roeVar, float f, float f2) {
        this.c = roeVar;
        this.a = f;
        this.b = f2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        roe roeVar = this.c;
        if (roeVar.T) {
            roeVar.Q = false;
            roeVar.requestLayout();
            return false;
        }
        ValueAnimator valueAnimator = roeVar.h0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(roeVar.N, 0.0f);
        roeVar.h0 = ofFloat;
        ofFloat.addUpdateListener(roeVar.i0);
        roeVar.h0.setDuration(300L);
        roeVar.h0.start();
        float measuredWidth = this.a - ((roeVar.getMeasuredWidth() - (roeVar.getMeasuredWidth() * 0.23f)) / 2.0f);
        float measuredHeight = this.b - ((roeVar.getMeasuredHeight() - (roeVar.getMeasuredHeight() * 0.23f)) / 2.0f);
        roeVar.getViewTreeObserver().removeOnPreDrawListener(this);
        roeVar.setTranslationX(measuredWidth);
        roeVar.setTranslationY(measuredHeight);
        roeVar.setScaleX(0.23f);
        roeVar.setScaleY(0.23f);
        roeVar.animate().setListener(null).cancel();
        roeVar.animate().setListener(new ooe(this, (byte) 0)).scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(300L).setStartDelay(0L).setInterpolator(c93.f).start();
        return false;
    }
}
