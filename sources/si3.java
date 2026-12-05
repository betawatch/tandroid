// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class si3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl3 b;

    public /* synthetic */ si3(rl3 rl3Var, byte b) {
        this.a = b;
        this.b = rl3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                rl3Var.T4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                rl3Var.Z4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                rl3Var.X4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
