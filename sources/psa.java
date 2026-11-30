// default package

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class psa extends TimeAnimator {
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
        setTimeListener(new TimeAnimator.TimeListener() { // from class: osa
            @Override // android.animation.TimeAnimator.TimeListener
            public final void onTimeUpdate(TimeAnimator timeAnimator, long j, long j2) {
                int i;
                psa psaVar = psa.this;
                int i2 = psaVar.a;
                if (i2 <= 0 || (i = psaVar.b) <= 0) {
                    psaVar.end();
                    return;
                }
                int i3 = i2 - 1;
                psaVar.a = i3;
                if (psaVar.c != null) {
                    float[] fArr = psaVar.e;
                    if (fArr == null || fArr.length != 2) {
                        psaVar.end();
                        return;
                    }
                    float interpolation = psaVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                    float[] fArr2 = psaVar.e;
                    float f = fArr2[0];
                    psaVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                    psaVar.c.onAnimationUpdate(psaVar);
                }
            }
        });
        int duration = (int) (getDuration() / gl.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
