// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hb8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wc8 b;

    public /* synthetic */ hb8(wc8 wc8Var, byte b) {
        this.a = b;
        this.b = wc8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wc8 wc8Var = this.b;
        switch (b) {
            case 0:
                wc8Var.B2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wc8Var.invalidate();
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wc8Var.n3 = floatValue;
                wc8Var.l3.setTransitionProgress(floatValue);
                break;
            default:
                wc8Var.F0(valueAnimator);
                break;
        }
    }
}
