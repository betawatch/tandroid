// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class f59 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i59 b;

    public /* synthetic */ f59(i59 i59Var, byte b) {
        this.a = b;
        this.b = i59Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        i59 i59Var = this.b;
        switch (b) {
            case 0:
                i59Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sh3 sh3Var = i59Var.H;
                if (sh3Var != null) {
                    sh3Var.invalidate();
                    break;
                }
                break;
            case 1:
                i59Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sh3 sh3Var2 = i59Var.H;
                if (sh3Var2 != null) {
                    sh3Var2.invalidate();
                    break;
                }
                break;
            case 2:
                i59Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sh3 sh3Var3 = i59Var.H;
                if (sh3Var3 != null) {
                    sh3Var3.invalidate();
                    break;
                }
                break;
            case 3:
                i59Var.getClass();
                i59Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                sh3 sh3Var4 = i59Var.H;
                if (sh3Var4 != null) {
                    sh3Var4.invalidate();
                    break;
                }
                break;
            case 4:
                i59Var.getClass();
                i59Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i59Var.F = true;
                sh3 sh3Var5 = i59Var.H;
                if (sh3Var5 != null) {
                    sh3Var5.invalidate();
                    break;
                }
                break;
            case 5:
                i59Var.getClass();
                i59Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i59Var.F = false;
                sh3 sh3Var6 = i59Var.H;
                if (sh3Var6 != null) {
                    sh3Var6.invalidate();
                    break;
                }
                break;
            case 6:
                i59Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sh3 sh3Var7 = i59Var.H;
                if (sh3Var7 != null) {
                    sh3Var7.invalidate();
                }
                vm0 vm0Var = i59Var.I;
                if (vm0Var != null) {
                    vm0Var.invalidate();
                    break;
                }
                break;
            default:
                i59Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sh3 sh3Var8 = i59Var.H;
                if (sh3Var8 != null) {
                    sh3Var8.invalidate();
                }
                vm0 vm0Var2 = i59Var.I;
                if (vm0Var2 != null) {
                    vm0Var2.invalidate();
                    break;
                }
                break;
        }
    }
}
