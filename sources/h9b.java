// default package

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class h9b extends TimeAnimator {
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
        setTimeListener(new TimeAnimator.TimeListener() { // from class: g9b
            @Override // android.animation.TimeAnimator.TimeListener
            public final void onTimeUpdate(TimeAnimator timeAnimator, long j, long j2) {
                int i;
                h9b h9bVar = h9b.this;
                int i2 = h9bVar.a;
                if (i2 <= 0 || (i = h9bVar.b) <= 0) {
                    h9bVar.end();
                    return;
                }
                int i3 = i2 - 1;
                h9bVar.a = i3;
                if (h9bVar.c != null) {
                    float[] fArr = h9bVar.e;
                    if (fArr == null || fArr.length != 2) {
                        h9bVar.end();
                        return;
                    }
                    float interpolation = h9bVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                    float[] fArr2 = h9bVar.e;
                    float f = fArr2[0];
                    h9bVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                    h9bVar.c.onAnimationUpdate(h9bVar);
                }
            }
        });
        int duration = (int) (getDuration() / an.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
