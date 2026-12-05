// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dt9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gt9 b;

    public /* synthetic */ dt9(gt9 gt9Var, byte b) {
        this.a = b;
        this.b = gt9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gt9 gt9Var = this.b;
        switch (b) {
            case 0:
                gt9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gt9Var.g();
                break;
            default:
                gt9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gt9Var.g();
                break;
        }
    }
}
