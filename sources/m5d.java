// default package

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class m5d implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ float b;
    public final /* synthetic */ o5d c;

    public m5d(o5d o5dVar, float f, float f2) {
        this.c = o5dVar;
        this.a = f;
        this.b = f2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        o5d o5dVar = this.c;
        if (o5dVar.T) {
            o5dVar.Q = false;
            o5dVar.requestLayout();
            return false;
        }
        ValueAnimator valueAnimator = o5dVar.h0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(o5dVar.N, 0.0f);
        o5dVar.h0 = ofFloat;
        ofFloat.addUpdateListener(o5dVar.i0);
        o5dVar.h0.setDuration(300L);
        o5dVar.h0.start();
        float measuredWidth = this.a - ((o5dVar.getMeasuredWidth() - (o5dVar.getMeasuredWidth() * 0.23f)) / 2.0f);
        float measuredHeight = this.b - ((o5dVar.getMeasuredHeight() - (o5dVar.getMeasuredHeight() * 0.23f)) / 2.0f);
        o5dVar.getViewTreeObserver().removeOnPreDrawListener(this);
        o5dVar.setTranslationX(measuredWidth);
        o5dVar.setTranslationY(measuredHeight);
        o5dVar.setScaleX(0.23f);
        o5dVar.setScaleY(0.23f);
        o5dVar.animate().setListener(null).cancel();
        o5dVar.animate().setListener(new rhb(this, (byte) 29)).scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(300L).setStartDelay(0L).setInterpolator(k93.f).start();
        return false;
    }
}
