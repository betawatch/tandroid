// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class se9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ue9 b;

    public /* synthetic */ se9(ue9 ue9Var, byte b) {
        this.a = b;
        this.b = ue9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ue9 ue9Var = this.b;
        switch (b) {
            case 0:
                ue9Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ul3 ul3Var = ue9Var.H;
                if (ul3Var != null) {
                    ul3Var.invalidate();
                    break;
                }
                break;
            case 1:
                ue9Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ul3 ul3Var2 = ue9Var.H;
                if (ul3Var2 != null) {
                    ul3Var2.invalidate();
                    break;
                }
                break;
            case 2:
                ue9Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ul3 ul3Var3 = ue9Var.H;
                if (ul3Var3 != null) {
                    ul3Var3.invalidate();
                    break;
                }
                break;
            case 3:
                ue9Var.getClass();
                ue9Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ul3 ul3Var4 = ue9Var.H;
                if (ul3Var4 != null) {
                    ul3Var4.invalidate();
                    break;
                }
                break;
            case 4:
                ue9Var.getClass();
                ue9Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ue9Var.F = true;
                ul3 ul3Var5 = ue9Var.H;
                if (ul3Var5 != null) {
                    ul3Var5.invalidate();
                    break;
                }
                break;
            case 5:
                ue9Var.getClass();
                ue9Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ue9Var.F = false;
                ul3 ul3Var6 = ue9Var.H;
                if (ul3Var6 != null) {
                    ul3Var6.invalidate();
                    break;
                }
                break;
            case 6:
                ue9Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ul3 ul3Var7 = ue9Var.H;
                if (ul3Var7 != null) {
                    ul3Var7.invalidate();
                }
                oo0 oo0Var = ue9Var.I;
                if (oo0Var != null) {
                    oo0Var.invalidate();
                    break;
                }
                break;
            default:
                ue9Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ul3 ul3Var8 = ue9Var.H;
                if (ul3Var8 != null) {
                    ul3Var8.invalidate();
                }
                oo0 oo0Var2 = ue9Var.I;
                if (oo0Var2 != null) {
                    oo0Var2.invalidate();
                    break;
                }
                break;
        }
    }
}
