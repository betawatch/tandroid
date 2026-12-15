// default package

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class rza extends TimeAnimator {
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
        setTimeListener(new TimeAnimator.TimeListener() { // from class: qza
            @Override // android.animation.TimeAnimator.TimeListener
            public final void onTimeUpdate(TimeAnimator timeAnimator, long j, long j2) {
                int i;
                rza rzaVar = rza.this;
                int i2 = rzaVar.a;
                if (i2 <= 0 || (i = rzaVar.b) <= 0) {
                    rzaVar.end();
                    return;
                }
                int i3 = i2 - 1;
                rzaVar.a = i3;
                if (rzaVar.c != null) {
                    float[] fArr = rzaVar.e;
                    if (fArr == null || fArr.length != 2) {
                        rzaVar.end();
                        return;
                    }
                    float interpolation = rzaVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                    float[] fArr2 = rzaVar.e;
                    float f = fArr2[0];
                    rzaVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                    rzaVar.c.onAnimationUpdate(rzaVar);
                }
            }
        });
        int duration = (int) (getDuration() / bm.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
