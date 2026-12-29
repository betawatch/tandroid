// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class l89 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n89 b;

    public /* synthetic */ l89(n89 n89Var, byte b) {
        this.a = b;
        this.b = n89Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        n89 n89Var = this.b;
        switch (b) {
            case 0:
                n89Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yi3 yi3Var = n89Var.H;
                if (yi3Var != null) {
                    yi3Var.invalidate();
                    break;
                }
                break;
            case 1:
                n89Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yi3 yi3Var2 = n89Var.H;
                if (yi3Var2 != null) {
                    yi3Var2.invalidate();
                    break;
                }
                break;
            case 2:
                n89Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yi3 yi3Var3 = n89Var.H;
                if (yi3Var3 != null) {
                    yi3Var3.invalidate();
                    break;
                }
                break;
            case 3:
                n89Var.getClass();
                n89Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                yi3 yi3Var4 = n89Var.H;
                if (yi3Var4 != null) {
                    yi3Var4.invalidate();
                    break;
                }
                break;
            case 4:
                n89Var.getClass();
                n89Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n89Var.F = true;
                yi3 yi3Var5 = n89Var.H;
                if (yi3Var5 != null) {
                    yi3Var5.invalidate();
                    break;
                }
                break;
            case 5:
                n89Var.getClass();
                n89Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n89Var.F = false;
                yi3 yi3Var6 = n89Var.H;
                if (yi3Var6 != null) {
                    yi3Var6.invalidate();
                    break;
                }
                break;
            case 6:
                n89Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yi3 yi3Var7 = n89Var.H;
                if (yi3Var7 != null) {
                    yi3Var7.invalidate();
                }
                sn0 sn0Var = n89Var.I;
                if (sn0Var != null) {
                    sn0Var.invalidate();
                    break;
                }
                break;
            default:
                n89Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yi3 yi3Var8 = n89Var.H;
                if (yi3Var8 != null) {
                    yi3Var8.invalidate();
                }
                sn0 sn0Var2 = n89Var.I;
                if (sn0Var2 != null) {
                    sn0Var2.invalidate();
                    break;
                }
                break;
        }
    }
}
