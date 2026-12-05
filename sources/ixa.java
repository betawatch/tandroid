// default package

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ixa extends TimeAnimator {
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
        setTimeListener(new TimeAnimator.TimeListener() { // from class: hxa
            @Override // android.animation.TimeAnimator.TimeListener
            public final void onTimeUpdate(TimeAnimator timeAnimator, long j, long j2) {
                int i;
                ixa ixaVar = ixa.this;
                int i2 = ixaVar.a;
                if (i2 <= 0 || (i = ixaVar.b) <= 0) {
                    ixaVar.end();
                    return;
                }
                int i3 = i2 - 1;
                ixaVar.a = i3;
                if (ixaVar.c != null) {
                    float[] fArr = ixaVar.e;
                    if (fArr == null || fArr.length != 2) {
                        ixaVar.end();
                        return;
                    }
                    float interpolation = ixaVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                    float[] fArr2 = ixaVar.e;
                    float f = fArr2[0];
                    ixaVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                    ixaVar.c.onAnimationUpdate(ixaVar);
                }
            }
        });
        int duration = (int) (getDuration() / pl.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
