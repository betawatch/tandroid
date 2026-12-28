// default package

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fya extends TimeAnimator {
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
        setTimeListener(new TimeAnimator.TimeListener() { // from class: eya
            @Override // android.animation.TimeAnimator.TimeListener
            public final void onTimeUpdate(TimeAnimator timeAnimator, long j, long j2) {
                int i;
                fya fyaVar = fya.this;
                int i2 = fyaVar.a;
                if (i2 <= 0 || (i = fyaVar.b) <= 0) {
                    fyaVar.end();
                    return;
                }
                int i3 = i2 - 1;
                fyaVar.a = i3;
                if (fyaVar.c != null) {
                    float[] fArr = fyaVar.e;
                    if (fArr == null || fArr.length != 2) {
                        fyaVar.end();
                        return;
                    }
                    float interpolation = fyaVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                    float[] fArr2 = fyaVar.e;
                    float f = fArr2[0];
                    fyaVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                    fyaVar.c.onAnimationUpdate(fyaVar);
                }
            }
        });
        int duration = (int) (getDuration() / nm.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
