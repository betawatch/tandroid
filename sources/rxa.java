// default package

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rxa extends TimeAnimator {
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
        setTimeListener(new TimeAnimator.TimeListener() { // from class: qxa
            @Override // android.animation.TimeAnimator.TimeListener
            public final void onTimeUpdate(TimeAnimator timeAnimator, long j, long j2) {
                int i;
                rxa rxaVar = rxa.this;
                int i2 = rxaVar.a;
                if (i2 <= 0 || (i = rxaVar.b) <= 0) {
                    rxaVar.end();
                    return;
                }
                int i3 = i2 - 1;
                rxaVar.a = i3;
                if (rxaVar.c != null) {
                    float[] fArr = rxaVar.e;
                    if (fArr == null || fArr.length != 2) {
                        rxaVar.end();
                        return;
                    }
                    float interpolation = rxaVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                    float[] fArr2 = rxaVar.e;
                    float f = fArr2[0];
                    rxaVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                    rxaVar.c.onAnimationUpdate(rxaVar);
                }
            }
        });
        int duration = (int) (getDuration() / ul.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
