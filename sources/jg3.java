// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jg3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tg3 b;

    public /* synthetic */ jg3(tg3 tg3Var, byte b) {
        this.a = b;
        this.b = tg3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tg3 tg3Var = this.b;
        switch (b) {
            case 0:
                tg3Var.W3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg3Var.invalidate();
                break;
            case 1:
                tg3Var.X3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg3Var.invalidate();
                break;
            default:
                tg3Var.z4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg3Var.invalidate();
                break;
        }
    }
}
