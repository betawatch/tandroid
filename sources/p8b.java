// default package

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class p8b extends TimeAnimator {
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
        setTimeListener(new TimeAnimator.TimeListener() { // from class: o8b
            @Override // android.animation.TimeAnimator.TimeListener
            public final void onTimeUpdate(TimeAnimator timeAnimator, long j, long j2) {
                int i;
                p8b p8bVar = p8b.this;
                int i2 = p8bVar.a;
                if (i2 <= 0 || (i = p8bVar.b) <= 0) {
                    p8bVar.end();
                    return;
                }
                int i3 = i2 - 1;
                p8bVar.a = i3;
                if (p8bVar.c != null) {
                    float[] fArr = p8bVar.e;
                    if (fArr == null || fArr.length != 2) {
                        p8bVar.end();
                        return;
                    }
                    float interpolation = p8bVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                    float[] fArr2 = p8bVar.e;
                    float f = fArr2[0];
                    p8bVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                    p8bVar.c.onAnimationUpdate(p8bVar);
                }
            }
        });
        int duration = (int) (getDuration() / cn.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
