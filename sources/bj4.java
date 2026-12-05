// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bj4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ij4 b;

    public /* synthetic */ bj4(ij4 ij4Var, byte b) {
        this.a = b;
        this.b = ij4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ij4 ij4Var = this.b;
        switch (b) {
            case 0:
                ij4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ij4Var.invalidate();
                break;
            default:
                ij4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ij4Var.invalidate();
                break;
        }
    }
}
