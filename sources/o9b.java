// default package

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class o9b extends TimeAnimator {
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
        setTimeListener(new TimeAnimator.TimeListener() { // from class: n9b
            @Override // android.animation.TimeAnimator.TimeListener
            public final void onTimeUpdate(TimeAnimator timeAnimator, long j, long j2) {
                int i;
                o9b o9bVar = o9b.this;
                int i2 = o9bVar.a;
                if (i2 <= 0 || (i = o9bVar.b) <= 0) {
                    o9bVar.end();
                    return;
                }
                int i3 = i2 - 1;
                o9bVar.a = i3;
                if (o9bVar.c != null) {
                    float[] fArr = o9bVar.e;
                    if (fArr == null || fArr.length != 2) {
                        o9bVar.end();
                        return;
                    }
                    float interpolation = o9bVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                    float[] fArr2 = o9bVar.e;
                    float f = fArr2[0];
                    o9bVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                    o9bVar.c.onAnimationUpdate(o9bVar);
                }
            }
        });
        int duration = (int) (getDuration() / cn.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
