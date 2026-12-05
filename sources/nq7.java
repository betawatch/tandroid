// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nq7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lr7 b;

    public /* synthetic */ nq7(lr7 lr7Var, byte b) {
        this.a = b;
        this.b = lr7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lr7 lr7Var = this.b;
        switch (b) {
            case 0:
                lr7Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lr7Var.Z1();
                break;
            default:
                lr7Var.k1();
                break;
        }
    }
}
