// default package

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class cuc implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ float b;
    public final /* synthetic */ euc c;

    public cuc(euc eucVar, float f, float f2) {
        this.c = eucVar;
        this.a = f;
        this.b = f2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        euc eucVar = this.c;
        if (eucVar.Q) {
            eucVar.N = false;
            eucVar.requestLayout();
            return false;
        }
        ValueAnimator valueAnimator = eucVar.e0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(eucVar.K, 0.0f);
        eucVar.e0 = ofFloat;
        ofFloat.addUpdateListener(eucVar.f0);
        eucVar.e0.setDuration(300L);
        eucVar.e0.start();
        float measuredWidth = this.a - ((eucVar.getMeasuredWidth() - (eucVar.getMeasuredWidth() * 0.23f)) / 2.0f);
        float measuredHeight = this.b - ((eucVar.getMeasuredHeight() - (eucVar.getMeasuredHeight() * 0.23f)) / 2.0f);
        eucVar.getViewTreeObserver().removeOnPreDrawListener(this);
        eucVar.setTranslationX(measuredWidth);
        eucVar.setTranslationY(measuredHeight);
        eucVar.setScaleX(0.23f);
        eucVar.setScaleY(0.23f);
        eucVar.animate().setListener(null).cancel();
        eucVar.animate().setListener(new hcb(this, (byte) 27)).scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(300L).setStartDelay(0L).setInterpolator(f73.f).start();
        return false;
    }
}
