// default package

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ita extends TimeAnimator {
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
        setTimeListener(new TimeAnimator.TimeListener() { // from class: hta
            @Override // android.animation.TimeAnimator.TimeListener
            public final void onTimeUpdate(TimeAnimator timeAnimator, long j, long j2) {
                int i;
                ita itaVar = ita.this;
                int i2 = itaVar.a;
                if (i2 <= 0 || (i = itaVar.b) <= 0) {
                    itaVar.end();
                    return;
                }
                int i3 = i2 - 1;
                itaVar.a = i3;
                if (itaVar.c != null) {
                    float[] fArr = itaVar.e;
                    if (fArr == null || fArr.length != 2) {
                        itaVar.end();
                        return;
                    }
                    float interpolation = itaVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                    float[] fArr2 = itaVar.e;
                    float f = fArr2[0];
                    itaVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                    itaVar.c.onAnimationUpdate(itaVar);
                }
            }
        });
        int duration = (int) (getDuration() / pm.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
