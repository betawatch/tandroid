// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sf9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uf9 b;

    public /* synthetic */ sf9(uf9 uf9Var, byte b) {
        this.a = b;
        this.b = uf9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        uf9 uf9Var = this.b;
        switch (b) {
            case 0:
                uf9Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vl3 vl3Var = uf9Var.H;
                if (vl3Var != null) {
                    vl3Var.invalidate();
                    break;
                }
                break;
            case 1:
                uf9Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vl3 vl3Var2 = uf9Var.H;
                if (vl3Var2 != null) {
                    vl3Var2.invalidate();
                    break;
                }
                break;
            case 2:
                uf9Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vl3 vl3Var3 = uf9Var.H;
                if (vl3Var3 != null) {
                    vl3Var3.invalidate();
                    break;
                }
                break;
            case 3:
                uf9Var.getClass();
                uf9Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                vl3 vl3Var4 = uf9Var.H;
                if (vl3Var4 != null) {
                    vl3Var4.invalidate();
                    break;
                }
                break;
            case 4:
                uf9Var.getClass();
                uf9Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uf9Var.F = true;
                vl3 vl3Var5 = uf9Var.H;
                if (vl3Var5 != null) {
                    vl3Var5.invalidate();
                    break;
                }
                break;
            case 5:
                uf9Var.getClass();
                uf9Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uf9Var.F = false;
                vl3 vl3Var6 = uf9Var.H;
                if (vl3Var6 != null) {
                    vl3Var6.invalidate();
                    break;
                }
                break;
            case 6:
                uf9Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vl3 vl3Var7 = uf9Var.H;
                if (vl3Var7 != null) {
                    vl3Var7.invalidate();
                }
                oo0 oo0Var = uf9Var.I;
                if (oo0Var != null) {
                    oo0Var.invalidate();
                    break;
                }
                break;
            default:
                uf9Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vl3 vl3Var8 = uf9Var.H;
                if (vl3Var8 != null) {
                    vl3Var8.invalidate();
                }
                oo0 oo0Var2 = uf9Var.I;
                if (oo0Var2 != null) {
                    oo0Var2.invalidate();
                    break;
                }
                break;
        }
    }
}
