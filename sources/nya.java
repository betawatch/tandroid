// default package

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nya extends TimeAnimator {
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
        setTimeListener(new TimeAnimator.TimeListener() { // from class: mya
            @Override // android.animation.TimeAnimator.TimeListener
            public final void onTimeUpdate(TimeAnimator timeAnimator, long j, long j2) {
                int i;
                nya nyaVar = nya.this;
                int i2 = nyaVar.a;
                if (i2 <= 0 || (i = nyaVar.b) <= 0) {
                    nyaVar.end();
                    return;
                }
                int i3 = i2 - 1;
                nyaVar.a = i3;
                if (nyaVar.c != null) {
                    float[] fArr = nyaVar.e;
                    if (fArr == null || fArr.length != 2) {
                        nyaVar.end();
                        return;
                    }
                    float interpolation = nyaVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                    float[] fArr2 = nyaVar.e;
                    float f = fArr2[0];
                    nyaVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                    nyaVar.c.onAnimationUpdate(nyaVar);
                }
            }
        });
        int duration = (int) (getDuration() / bm.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
