// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gp9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jp9 b;

    public /* synthetic */ gp9(jp9 jp9Var, byte b) {
        this.a = b;
        this.b = jp9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jp9 jp9Var = this.b;
        switch (b) {
            case 0:
                jp9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jp9Var.g();
                break;
            default:
                jp9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jp9Var.g();
                break;
        }
    }
}
