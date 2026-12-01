// default package

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class bva extends TimeAnimator {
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
        setTimeListener(new TimeAnimator.TimeListener() { // from class: ava
            @Override // android.animation.TimeAnimator.TimeListener
            public final void onTimeUpdate(TimeAnimator timeAnimator, long j, long j2) {
                int i;
                bva bvaVar = bva.this;
                int i2 = bvaVar.a;
                if (i2 <= 0 || (i = bvaVar.b) <= 0) {
                    bvaVar.end();
                    return;
                }
                int i3 = i2 - 1;
                bvaVar.a = i3;
                if (bvaVar.c != null) {
                    float[] fArr = bvaVar.e;
                    if (fArr == null || fArr.length != 2) {
                        bvaVar.end();
                        return;
                    }
                    float interpolation = bvaVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                    float[] fArr2 = bvaVar.e;
                    float f = fArr2[0];
                    bvaVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                    bvaVar.c.onAnimationUpdate(bvaVar);
                }
            }
        });
        int duration = (int) (getDuration() / gl.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
