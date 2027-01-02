// default package

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ssf implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ float b;
    public final /* synthetic */ usf c;

    public ssf(usf usfVar, float f, float f2) {
        this.c = usfVar;
        this.a = f;
        this.b = f2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        usf usfVar = this.c;
        if (usfVar.T) {
            usfVar.Q = false;
            usfVar.requestLayout();
            return false;
        }
        ValueAnimator valueAnimator = usfVar.h0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(usfVar.N, 0.0f);
        usfVar.h0 = ofFloat;
        ofFloat.addUpdateListener(usfVar.i0);
        usfVar.h0.setDuration(300L);
        usfVar.h0.start();
        float measuredWidth = this.a - ((usfVar.getMeasuredWidth() - (usfVar.getMeasuredWidth() * 0.23f)) / 2.0f);
        float measuredHeight = this.b - ((usfVar.getMeasuredHeight() - (usfVar.getMeasuredHeight() * 0.23f)) / 2.0f);
        usfVar.getViewTreeObserver().removeOnPreDrawListener(this);
        usfVar.setTranslationX(measuredWidth);
        usfVar.setTranslationY(measuredHeight);
        usfVar.setScaleX(0.23f);
        usfVar.setScaleY(0.23f);
        usfVar.animate().setListener(null).cancel();
        usfVar.animate().setListener(new hsf(this, (byte) 1)).scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(300L).setStartDelay(0L).setInterpolator(q33.f).start();
        return false;
    }
}
