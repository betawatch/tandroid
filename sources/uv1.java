// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uv1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yl7 b;

    public /* synthetic */ uv1(yl7 yl7Var, byte b) {
        this.a = b;
        this.b = yl7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yl7 yl7Var = this.b;
        switch (b) {
            case 0:
                yl7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                yl7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                yl7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
