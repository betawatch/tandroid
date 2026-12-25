// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class fw4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw4 b;

    public /* synthetic */ fw4(hw4 hw4Var, byte b) {
        this.a = b;
        this.b = hw4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hw4 hw4Var = this.b;
        switch (b) {
            case 0:
                hw4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hw4Var.invalidate();
                break;
            case 1:
                hw4Var.getClass();
                hw4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                hw4Var.invalidate();
                break;
            default:
                hw4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hw4Var.invalidate();
                break;
        }
    }
}
