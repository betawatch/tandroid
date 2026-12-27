// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q01 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x01 b;

    public /* synthetic */ q01(x01 x01Var, byte b) {
        this.a = b;
        this.b = x01Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        x01 x01Var = this.b;
        switch (b) {
            case 0:
                x01Var.c0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x01Var.invalidate();
                break;
            case 1:
                x01Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            default:
                x01Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x01Var.invalidate();
                break;
        }
    }
}
