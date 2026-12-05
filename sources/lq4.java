// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lq4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nq4 b;

    public /* synthetic */ lq4(nq4 nq4Var, byte b) {
        this.a = b;
        this.b = nq4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nq4 nq4Var = this.b;
        switch (b) {
            case 0:
                nq4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nq4Var.invalidate();
                break;
            case 1:
                nq4Var.getClass();
                nq4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                nq4Var.invalidate();
                break;
            default:
                nq4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nq4Var.invalidate();
                break;
        }
    }
}
