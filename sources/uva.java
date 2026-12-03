// default package

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class uva extends TimeAnimator {
    public int a;
    public int b;
    public ValueAnimator.AnimatorUpdateListener c;
    public Float d;
    public float[] e;

    @Override // android.animation.ValueAnimator
    public final void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.c = animatorUpdateListener;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void end() {
        this.c = null;
        super.end();
    }

    @Override // android.animation.ValueAnimator
    public final Object getAnimatedValue() {
        return this.d;
    }

    @Override // android.animation.ValueAnimator
    public final void setFloatValues(float[] fArr) {
        super.setFloatValues(fArr);
        this.e = fArr;
    }

    @Override // android.animation.TimeAnimator, android.animation.ValueAnimator, android.animation.Animator
    public final void start() {
        setTimeListener(new TimeAnimator.TimeListener() { // from class: tva
            @Override // android.animation.TimeAnimator.TimeListener
            public final void onTimeUpdate(TimeAnimator timeAnimator, long j, long j2) {
                int i;
                uva uvaVar = uva.this;
                int i2 = uvaVar.a;
                if (i2 <= 0 || (i = uvaVar.b) <= 0) {
                    uvaVar.end();
                    return;
                }
                int i3 = i2 - 1;
                uvaVar.a = i3;
                if (uvaVar.c != null) {
                    float[] fArr = uvaVar.e;
                    if (fArr == null || fArr.length != 2) {
                        uvaVar.end();
                        return;
                    }
                    float interpolation = uvaVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                    float[] fArr2 = uvaVar.e;
                    float f = fArr2[0];
                    uvaVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                    uvaVar.c.onAnimationUpdate(uvaVar);
                }
            }
        });
        int duration = (int) (getDuration() / ol.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
