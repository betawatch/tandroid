// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rp8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ up8 b;

    public /* synthetic */ rp8(up8 up8Var, byte b) {
        this.a = b;
        this.b = up8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        up8 up8Var = this.b;
        switch (b) {
            case 0:
                up8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                up8Var.c(true);
                break;
            default:
                up8Var.getClass();
                up8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                up8Var.c(true);
                break;
        }
    }
}
