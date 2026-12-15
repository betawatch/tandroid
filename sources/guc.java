// default package

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class guc implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ float b;
    public final /* synthetic */ iuc c;

    public guc(iuc iucVar, float f, float f2) {
        this.c = iucVar;
        this.a = f;
        this.b = f2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        iuc iucVar = this.c;
        if (iucVar.Q) {
            iucVar.N = false;
            iucVar.requestLayout();
            return false;
        }
        ValueAnimator valueAnimator = iucVar.e0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(iucVar.K, 0.0f);
        iucVar.e0 = ofFloat;
        ofFloat.addUpdateListener(iucVar.f0);
        iucVar.e0.setDuration(300L);
        iucVar.e0.start();
        float measuredWidth = this.a - ((iucVar.getMeasuredWidth() - (iucVar.getMeasuredWidth() * 0.23f)) / 2.0f);
        float measuredHeight = this.b - ((iucVar.getMeasuredHeight() - (iucVar.getMeasuredHeight() * 0.23f)) / 2.0f);
        iucVar.getViewTreeObserver().removeOnPreDrawListener(this);
        iucVar.setTranslationX(measuredWidth);
        iucVar.setTranslationY(measuredHeight);
        iucVar.setScaleX(0.23f);
        iucVar.setScaleY(0.23f);
        iucVar.animate().setListener(null).cancel();
        iucVar.animate().setListener(new kcb(this, (byte) 27)).scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(300L).setStartDelay(0L).setInterpolator(f73.f).start();
        return false;
    }
}
