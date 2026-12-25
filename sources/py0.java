// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class py0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rz0 b;

    public /* synthetic */ py0(rz0 rz0Var, byte b) {
        this.a = b;
        this.b = rz0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rz0 rz0Var = this.b;
        switch (b) {
            case 0:
                rz0Var.V0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rz0Var.h();
                break;
            default:
                rz0Var.I.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
