// default package

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class mxc implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ float b;
    public final /* synthetic */ oxc c;

    public mxc(oxc oxcVar, float f, float f2) {
        this.c = oxcVar;
        this.a = f;
        this.b = f2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        oxc oxcVar = this.c;
        if (oxcVar.Q) {
            oxcVar.N = false;
            oxcVar.requestLayout();
            return false;
        }
        ValueAnimator valueAnimator = oxcVar.e0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(oxcVar.K, 0.0f);
        oxcVar.e0 = ofFloat;
        ofFloat.addUpdateListener(oxcVar.f0);
        oxcVar.e0.setDuration(300L);
        oxcVar.e0.start();
        float measuredWidth = this.a - ((oxcVar.getMeasuredWidth() - (oxcVar.getMeasuredWidth() * 0.23f)) / 2.0f);
        float measuredHeight = this.b - ((oxcVar.getMeasuredHeight() - (oxcVar.getMeasuredHeight() * 0.23f)) / 2.0f);
        oxcVar.getViewTreeObserver().removeOnPreDrawListener(this);
        oxcVar.setTranslationX(measuredWidth);
        oxcVar.setTranslationY(measuredHeight);
        oxcVar.setScaleX(0.23f);
        oxcVar.setScaleY(0.23f);
        oxcVar.animate().setListener(null).cancel();
        oxcVar.animate().setListener(new eeb(this, (byte) 27)).scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(300L).setStartDelay(0L).setInterpolator(a73.f).start();
        return false;
    }
}
