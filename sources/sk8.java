// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sk8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uk8 b;

    public /* synthetic */ sk8(uk8 uk8Var, byte b) {
        this.a = b;
        this.b = uk8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        uk8 uk8Var = this.b;
        switch (b) {
            case 0:
                uk8Var.getClass();
                uk8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uk8Var.invalidate();
                break;
            default:
                uk8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uk8Var.invalidate();
                break;
        }
    }
}
