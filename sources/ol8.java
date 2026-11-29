// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ol8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl8 b;

    public /* synthetic */ ol8(rl8 rl8Var, byte b) {
        this.a = b;
        this.b = rl8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rl8 rl8Var = this.b;
        switch (b) {
            case 0:
                rl8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rl8Var.c(true);
                break;
            default:
                rl8Var.getClass();
                rl8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rl8Var.c(true);
                break;
        }
    }
}
