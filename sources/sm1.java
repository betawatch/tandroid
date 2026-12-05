// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sm1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;

    public /* synthetic */ sm1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.x3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bw1Var.Uc();
                break;
            case 1:
                bw1Var.db = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bw1Var.N7();
                break;
            case 2:
                bw1Var.db = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bw1Var.N7();
                break;
            case 3:
                bw1Var.x3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bw1Var.Uc();
                break;
            default:
                bw1Var.c9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pu1 pu1Var = bw1Var.m1;
                if (pu1Var != null) {
                    pu1Var.invalidate();
                    bw1Var.A0.invalidate();
                    break;
                }
                break;
        }
    }
}
