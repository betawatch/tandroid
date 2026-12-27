// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jx1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lu7 b;

    public /* synthetic */ jx1(lu7 lu7Var, byte b) {
        this.a = b;
        this.b = lu7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lu7 lu7Var = this.b;
        switch (b) {
            case 0:
                lu7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                lu7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                lu7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
