// default package

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class i8b extends TimeAnimator {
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
        setTimeListener(new TimeAnimator.TimeListener() { // from class: h8b
            @Override // android.animation.TimeAnimator.TimeListener
            public final void onTimeUpdate(TimeAnimator timeAnimator, long j, long j2) {
                int i;
                i8b i8bVar = i8b.this;
                int i2 = i8bVar.a;
                if (i2 <= 0 || (i = i8bVar.b) <= 0) {
                    i8bVar.end();
                    return;
                }
                int i3 = i2 - 1;
                i8bVar.a = i3;
                if (i8bVar.c != null) {
                    float[] fArr = i8bVar.e;
                    if (fArr == null || fArr.length != 2) {
                        i8bVar.end();
                        return;
                    }
                    float interpolation = i8bVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                    float[] fArr2 = i8bVar.e;
                    float f = fArr2[0];
                    i8bVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                    i8bVar.c.onAnimationUpdate(i8bVar);
                }
            }
        });
        int duration = (int) (getDuration() / an.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
