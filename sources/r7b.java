// default package

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class r7b extends TimeAnimator {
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
        setTimeListener(new TimeAnimator.TimeListener() { // from class: q7b
            @Override // android.animation.TimeAnimator.TimeListener
            public final void onTimeUpdate(TimeAnimator timeAnimator, long j, long j2) {
                int i;
                r7b r7bVar = r7b.this;
                int i2 = r7bVar.a;
                if (i2 <= 0 || (i = r7bVar.b) <= 0) {
                    r7bVar.end();
                    return;
                }
                int i3 = i2 - 1;
                r7bVar.a = i3;
                if (r7bVar.c != null) {
                    float[] fArr = r7bVar.e;
                    if (fArr == null || fArr.length != 2) {
                        r7bVar.end();
                        return;
                    }
                    float interpolation = r7bVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                    float[] fArr2 = r7bVar.e;
                    float f = fArr2[0];
                    r7bVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                    r7bVar.c.onAnimationUpdate(r7bVar);
                }
            }
        });
        int duration = (int) (getDuration() / cm.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
