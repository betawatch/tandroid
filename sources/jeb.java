// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jeb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qeb b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;

    public /* synthetic */ jeb(qeb qebVar, float f, float f2, byte b) {
        this.a = b;
        this.b = qebVar;
        this.c = f;
        this.d = f2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        qeb qebVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qebVar.setScrollY((int) pl.T1(f2, 0.0f, floatValue));
                peb pebVar = qebVar.b0;
                pebVar.x = pl.T1(f, 0.0f, floatValue);
                pebVar.invalidate();
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qebVar.setScrollY((int) pl.T1(f2, Math.min((qebVar.getMeasuredHeight() - qebVar.u0) - pl.M(64.0f), qebVar.r0.getBottom() - qebVar.getMeasuredHeight()), floatValue2));
                peb pebVar2 = qebVar.b0;
                pebVar2.x = pl.T1(f, 1.0f, floatValue2);
                pebVar2.invalidate();
                break;
        }
    }
}
