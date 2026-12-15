// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j79 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l79 b;

    public /* synthetic */ j79(l79 l79Var, byte b) {
        this.a = b;
        this.b = l79Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        l79 l79Var = this.b;
        switch (b) {
            case 0:
                l79Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki3 ki3Var = l79Var.H;
                if (ki3Var != null) {
                    ki3Var.invalidate();
                    break;
                }
                break;
            case 1:
                l79Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki3 ki3Var2 = l79Var.H;
                if (ki3Var2 != null) {
                    ki3Var2.invalidate();
                    break;
                }
                break;
            case 2:
                l79Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki3 ki3Var3 = l79Var.H;
                if (ki3Var3 != null) {
                    ki3Var3.invalidate();
                    break;
                }
                break;
            case 3:
                l79Var.getClass();
                l79Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ki3 ki3Var4 = l79Var.H;
                if (ki3Var4 != null) {
                    ki3Var4.invalidate();
                    break;
                }
                break;
            case 4:
                l79Var.getClass();
                l79Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l79Var.F = true;
                ki3 ki3Var5 = l79Var.H;
                if (ki3Var5 != null) {
                    ki3Var5.invalidate();
                    break;
                }
                break;
            case 5:
                l79Var.getClass();
                l79Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l79Var.F = false;
                ki3 ki3Var6 = l79Var.H;
                if (ki3Var6 != null) {
                    ki3Var6.invalidate();
                    break;
                }
                break;
            case 6:
                l79Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki3 ki3Var7 = l79Var.H;
                if (ki3Var7 != null) {
                    ki3Var7.invalidate();
                }
                bn0 bn0Var = l79Var.I;
                if (bn0Var != null) {
                    bn0Var.invalidate();
                    break;
                }
                break;
            default:
                l79Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki3 ki3Var8 = l79Var.H;
                if (ki3Var8 != null) {
                    ki3Var8.invalidate();
                }
                bn0 bn0Var2 = l79Var.I;
                if (bn0Var2 != null) {
                    bn0Var2.invalidate();
                    break;
                }
                break;
        }
    }
}
