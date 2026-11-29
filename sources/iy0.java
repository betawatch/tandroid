// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iy0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ky0 b;

    public /* synthetic */ iy0(ky0 ky0Var, byte b) {
        this.a = b;
        this.b = ky0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ky0 ky0Var = this.b;
        switch (b) {
            case 0:
                my0 my0Var = ky0Var.H;
                my0Var.b.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                my0Var.f0();
                my0Var.o0(my0Var.b.getTranslationY());
                ky0Var.invalidate();
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ky0Var.E = floatValue;
                my0 my0Var2 = ky0Var.H;
                my0Var2.b.setTranslationX(floatValue);
                my0Var2.c.invalidate();
                break;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ky0Var.E = floatValue2;
                my0 my0Var3 = ky0Var.H;
                my0Var3.b.setTranslationX(floatValue2);
                my0Var3.c.invalidate();
                break;
            case 3:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                my0 my0Var4 = ky0Var.H;
                my0Var4.Z.setAlpha(my0Var4.p0 ? (int) (my0Var4.q0 * floatValue3) : 0);
                break;
            default:
                my0 my0Var5 = ky0Var.H;
                dy0 dy0Var = my0Var5.c;
                if (dy0Var != null) {
                    dy0Var.invalidate();
                }
                my0Var5.f0();
                break;
        }
    }
}
