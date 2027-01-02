// default package

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class moa extends TimeAnimator {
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
        setTimeListener(new TimeAnimator.TimeListener() { // from class: loa
            @Override // android.animation.TimeAnimator.TimeListener
            public final void onTimeUpdate(TimeAnimator timeAnimator, long j, long j2) {
                int i;
                moa moaVar = moa.this;
                int i2 = moaVar.a;
                if (i2 <= 0 || (i = moaVar.b) <= 0) {
                    moaVar.end();
                    return;
                }
                int i3 = i2 - 1;
                moaVar.a = i3;
                if (moaVar.c != null) {
                    float[] fArr = moaVar.e;
                    if (fArr == null || fArr.length != 2) {
                        moaVar.end();
                        return;
                    }
                    float interpolation = moaVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                    float[] fArr2 = moaVar.e;
                    float f = fArr2[0];
                    moaVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                    moaVar.c.onAnimationUpdate(moaVar);
                }
            }
        });
        int duration = (int) (getDuration() / pm.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
