// default package

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class hya extends TimeAnimator {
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
        setTimeListener(new TimeAnimator.TimeListener() { // from class: gya
            @Override // android.animation.TimeAnimator.TimeListener
            public final void onTimeUpdate(TimeAnimator timeAnimator, long j, long j2) {
                int i;
                hya hyaVar = hya.this;
                int i2 = hyaVar.a;
                if (i2 <= 0 || (i = hyaVar.b) <= 0) {
                    hyaVar.end();
                    return;
                }
                int i3 = i2 - 1;
                hyaVar.a = i3;
                if (hyaVar.c != null) {
                    float[] fArr = hyaVar.e;
                    if (fArr == null || fArr.length != 2) {
                        hyaVar.end();
                        return;
                    }
                    float interpolation = hyaVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                    float[] fArr2 = hyaVar.e;
                    float f = fArr2[0];
                    hyaVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                    hyaVar.c.onAnimationUpdate(hyaVar);
                }
            }
        });
        int duration = (int) (getDuration() / am.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
