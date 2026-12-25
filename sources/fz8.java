// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class fz8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iz8 b;

    public /* synthetic */ fz8(iz8 iz8Var, byte b) {
        this.a = b;
        this.b = iz8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        iz8 iz8Var = this.b;
        switch (b) {
            case 0:
                iz8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iz8Var.c(true);
                break;
            default:
                iz8Var.getClass();
                iz8Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iz8Var.c(true);
                break;
        }
    }
}
