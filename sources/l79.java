// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l79 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n79 b;

    public /* synthetic */ l79(n79 n79Var, byte b) {
        this.a = b;
        this.b = n79Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        n79 n79Var = this.b;
        switch (b) {
            case 0:
                n79Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki3 ki3Var = n79Var.H;
                if (ki3Var != null) {
                    ki3Var.invalidate();
                    break;
                }
                break;
            case 1:
                n79Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki3 ki3Var2 = n79Var.H;
                if (ki3Var2 != null) {
                    ki3Var2.invalidate();
                    break;
                }
                break;
            case 2:
                n79Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki3 ki3Var3 = n79Var.H;
                if (ki3Var3 != null) {
                    ki3Var3.invalidate();
                    break;
                }
                break;
            case 3:
                n79Var.getClass();
                n79Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ki3 ki3Var4 = n79Var.H;
                if (ki3Var4 != null) {
                    ki3Var4.invalidate();
                    break;
                }
                break;
            case 4:
                n79Var.getClass();
                n79Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n79Var.F = true;
                ki3 ki3Var5 = n79Var.H;
                if (ki3Var5 != null) {
                    ki3Var5.invalidate();
                    break;
                }
                break;
            case 5:
                n79Var.getClass();
                n79Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n79Var.F = false;
                ki3 ki3Var6 = n79Var.H;
                if (ki3Var6 != null) {
                    ki3Var6.invalidate();
                    break;
                }
                break;
            case 6:
                n79Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki3 ki3Var7 = n79Var.H;
                if (ki3Var7 != null) {
                    ki3Var7.invalidate();
                }
                bn0 bn0Var = n79Var.I;
                if (bn0Var != null) {
                    bn0Var.invalidate();
                    break;
                }
                break;
            default:
                n79Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki3 ki3Var8 = n79Var.H;
                if (ki3Var8 != null) {
                    ki3Var8.invalidate();
                }
                bn0 bn0Var2 = n79Var.I;
                if (bn0Var2 != null) {
                    bn0Var2.invalidate();
                    break;
                }
                break;
        }
    }
}
