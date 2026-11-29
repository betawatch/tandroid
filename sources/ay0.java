// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ay0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ my0 b;

    public /* synthetic */ ay0(my0 my0Var, byte b) {
        this.a = b;
        this.b = my0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        my0 my0Var = this.b;
        switch (b) {
            case 0:
                my0Var.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dy0 dy0Var = my0Var.c;
                if (dy0Var != null) {
                    dy0Var.invalidate();
                    break;
                }
                break;
            case 1:
                my0Var.f0();
                break;
            case 2:
                my0Var.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dy0 dy0Var2 = my0Var.c;
                if (dy0Var2 != null) {
                    dy0Var2.invalidate();
                    break;
                }
                break;
            case 3:
                my0Var.f0();
                break;
            case 4:
                my0Var.f0();
                break;
            case 5:
                my0Var.f0();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                my0Var.x0(my0Var.Y.intValue(), intValue, intValue);
                break;
        }
    }
}
