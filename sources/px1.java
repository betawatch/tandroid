// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class px1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pu7 b;

    public /* synthetic */ px1(pu7 pu7Var, byte b) {
        this.a = b;
        this.b = pu7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pu7 pu7Var = this.b;
        switch (b) {
            case 0:
                pu7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                pu7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                pu7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
