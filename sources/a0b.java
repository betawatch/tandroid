// default package

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class a0b extends TimeAnimator {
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
        setTimeListener(new TimeAnimator.TimeListener() { // from class: zza
            @Override // android.animation.TimeAnimator.TimeListener
            public final void onTimeUpdate(TimeAnimator timeAnimator, long j, long j2) {
                int i;
                a0b a0bVar = a0b.this;
                int i2 = a0bVar.a;
                if (i2 <= 0 || (i = a0bVar.b) <= 0) {
                    a0bVar.end();
                    return;
                }
                int i3 = i2 - 1;
                a0bVar.a = i3;
                if (a0bVar.c != null) {
                    float[] fArr = a0bVar.e;
                    if (fArr == null || fArr.length != 2) {
                        a0bVar.end();
                        return;
                    }
                    float interpolation = a0bVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                    float[] fArr2 = a0bVar.e;
                    float f = fArr2[0];
                    a0bVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                    a0bVar.c.onAnimationUpdate(a0bVar);
                }
            }
        });
        int duration = (int) (getDuration() / nm.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
