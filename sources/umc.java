// default package

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class umc implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ float b;
    public final /* synthetic */ wmc c;

    public umc(wmc wmcVar, float f, float f2) {
        this.c = wmcVar;
        this.a = f;
        this.b = f2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        wmc wmcVar = this.c;
        if (wmcVar.Q) {
            wmcVar.N = false;
            wmcVar.requestLayout();
            return false;
        }
        ValueAnimator valueAnimator = wmcVar.e0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(wmcVar.K, 0.0f);
        wmcVar.e0 = ofFloat;
        ofFloat.addUpdateListener(wmcVar.f0);
        wmcVar.e0.setDuration(300L);
        wmcVar.e0.start();
        float measuredWidth = this.a - ((wmcVar.getMeasuredWidth() - (wmcVar.getMeasuredWidth() * 0.23f)) / 2.0f);
        float measuredHeight = this.b - ((wmcVar.getMeasuredHeight() - (wmcVar.getMeasuredHeight() * 0.23f)) / 2.0f);
        wmcVar.getViewTreeObserver().removeOnPreDrawListener(this);
        wmcVar.setTranslationX(measuredWidth);
        wmcVar.setTranslationY(measuredHeight);
        wmcVar.setScaleX(0.23f);
        wmcVar.setScaleY(0.23f);
        wmcVar.animate().setListener(null).cancel();
        wmcVar.animate().setListener(new ocb(this, (byte) 20)).scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(300L).setStartDelay(0L).setInterpolator(r53.f).start();
        return false;
    }
}
