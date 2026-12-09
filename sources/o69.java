// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o69 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q69 b;

    public /* synthetic */ o69(q69 q69Var, byte b) {
        this.a = b;
        this.b = q69Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        q69 q69Var = this.b;
        switch (b) {
            case 0:
                q69Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yh3 yh3Var = q69Var.H;
                if (yh3Var != null) {
                    yh3Var.invalidate();
                    break;
                }
                break;
            case 1:
                q69Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yh3 yh3Var2 = q69Var.H;
                if (yh3Var2 != null) {
                    yh3Var2.invalidate();
                    break;
                }
                break;
            case 2:
                q69Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yh3 yh3Var3 = q69Var.H;
                if (yh3Var3 != null) {
                    yh3Var3.invalidate();
                    break;
                }
                break;
            case 3:
                q69Var.getClass();
                q69Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                yh3 yh3Var4 = q69Var.H;
                if (yh3Var4 != null) {
                    yh3Var4.invalidate();
                    break;
                }
                break;
            case 4:
                q69Var.getClass();
                q69Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q69Var.F = true;
                yh3 yh3Var5 = q69Var.H;
                if (yh3Var5 != null) {
                    yh3Var5.invalidate();
                    break;
                }
                break;
            case 5:
                q69Var.getClass();
                q69Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q69Var.F = false;
                yh3 yh3Var6 = q69Var.H;
                if (yh3Var6 != null) {
                    yh3Var6.invalidate();
                    break;
                }
                break;
            case 6:
                q69Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yh3 yh3Var7 = q69Var.H;
                if (yh3Var7 != null) {
                    yh3Var7.invalidate();
                }
                an0 an0Var = q69Var.I;
                if (an0Var != null) {
                    an0Var.invalidate();
                    break;
                }
                break;
            default:
                q69Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yh3 yh3Var8 = q69Var.H;
                if (yh3Var8 != null) {
                    yh3Var8.invalidate();
                }
                an0 an0Var2 = q69Var.I;
                if (an0Var2 != null) {
                    an0Var2.invalidate();
                    break;
                }
                break;
        }
    }
}
