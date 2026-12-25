// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class eu8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gu8 b;

    public /* synthetic */ eu8(gu8 gu8Var, byte b) {
        this.a = b;
        this.b = gu8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gu8 gu8Var = this.b;
        switch (b) {
            case 0:
                gu8Var.getClass();
                gu8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gu8Var.invalidate();
                break;
            default:
                gu8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gu8Var.invalidate();
                break;
        }
    }
}
