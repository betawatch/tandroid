// default package

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class t1b extends TimeAnimator {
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
        setTimeListener(new TimeAnimator.TimeListener() { // from class: s1b
            @Override // android.animation.TimeAnimator.TimeListener
            public final void onTimeUpdate(TimeAnimator timeAnimator, long j, long j2) {
                int i;
                t1b t1bVar = t1b.this;
                int i2 = t1bVar.a;
                if (i2 <= 0 || (i = t1bVar.b) <= 0) {
                    t1bVar.end();
                    return;
                }
                int i3 = i2 - 1;
                t1bVar.a = i3;
                if (t1bVar.c != null) {
                    float[] fArr = t1bVar.e;
                    if (fArr == null || fArr.length != 2) {
                        t1bVar.end();
                        return;
                    }
                    float interpolation = t1bVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                    float[] fArr2 = t1bVar.e;
                    float f = fArr2[0];
                    t1bVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                    t1bVar.c.onAnimationUpdate(t1bVar);
                }
            }
        });
        int duration = (int) (getDuration() / bm.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
