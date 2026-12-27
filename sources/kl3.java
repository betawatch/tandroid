// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kl3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ul3 b;

    public /* synthetic */ kl3(ul3 ul3Var, byte b) {
        this.a = b;
        this.b = ul3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ul3 ul3Var = this.b;
        switch (b) {
            case 0:
                ul3Var.Z3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ul3Var.invalidate();
                break;
            case 1:
                ul3Var.a4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ul3Var.invalidate();
                break;
            default:
                ul3Var.C4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ul3Var.invalidate();
                break;
        }
    }
}
