// default package

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class uza extends TimeAnimator {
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
        setTimeListener(new TimeAnimator.TimeListener() { // from class: tza
            @Override // android.animation.TimeAnimator.TimeListener
            public final void onTimeUpdate(TimeAnimator timeAnimator, long j, long j2) {
                int i;
                uza uzaVar = uza.this;
                int i2 = uzaVar.a;
                if (i2 <= 0 || (i = uzaVar.b) <= 0) {
                    uzaVar.end();
                    return;
                }
                int i3 = i2 - 1;
                uzaVar.a = i3;
                if (uzaVar.c != null) {
                    float[] fArr = uzaVar.e;
                    if (fArr == null || fArr.length != 2) {
                        uzaVar.end();
                        return;
                    }
                    float interpolation = uzaVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                    float[] fArr2 = uzaVar.e;
                    float f = fArr2[0];
                    uzaVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                    uzaVar.c.onAnimationUpdate(uzaVar);
                }
            }
        });
        int duration = (int) (getDuration() / bm.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
