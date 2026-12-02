// default package

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class cva extends TimeAnimator {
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
        setTimeListener(new TimeAnimator.TimeListener() { // from class: bva
            @Override // android.animation.TimeAnimator.TimeListener
            public final void onTimeUpdate(TimeAnimator timeAnimator, long j, long j2) {
                int i;
                cva cvaVar = cva.this;
                int i2 = cvaVar.a;
                if (i2 <= 0 || (i = cvaVar.b) <= 0) {
                    cvaVar.end();
                    return;
                }
                int i3 = i2 - 1;
                cvaVar.a = i3;
                if (cvaVar.c != null) {
                    float[] fArr = cvaVar.e;
                    if (fArr == null || fArr.length != 2) {
                        cvaVar.end();
                        return;
                    }
                    float interpolation = cvaVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                    float[] fArr2 = cvaVar.e;
                    float f = fArr2[0];
                    cvaVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                    cvaVar.c.onAnimationUpdate(cvaVar);
                }
            }
        });
        int duration = (int) (getDuration() / gl.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
