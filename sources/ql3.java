// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ql3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ am3 b;

    public /* synthetic */ ql3(am3 am3Var, byte b) {
        this.a = b;
        this.b = am3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        am3 am3Var = this.b;
        switch (b) {
            case 0:
                am3Var.Y3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                am3Var.invalidate();
                break;
            case 1:
                am3Var.Z3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                am3Var.invalidate();
                break;
            default:
                am3Var.B4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                am3Var.invalidate();
                break;
        }
    }
}
