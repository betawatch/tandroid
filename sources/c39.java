// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class c39 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e39 b;

    public /* synthetic */ c39(e39 e39Var, byte b) {
        this.a = b;
        this.b = e39Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        e39 e39Var = this.b;
        switch (b) {
            case 0:
                e39Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hh3 hh3Var = e39Var.H;
                if (hh3Var != null) {
                    hh3Var.invalidate();
                    break;
                }
                break;
            case 1:
                e39Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hh3 hh3Var2 = e39Var.H;
                if (hh3Var2 != null) {
                    hh3Var2.invalidate();
                    break;
                }
                break;
            case 2:
                e39Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hh3 hh3Var3 = e39Var.H;
                if (hh3Var3 != null) {
                    hh3Var3.invalidate();
                    break;
                }
                break;
            case 3:
                e39Var.getClass();
                e39Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                hh3 hh3Var4 = e39Var.H;
                if (hh3Var4 != null) {
                    hh3Var4.invalidate();
                    break;
                }
                break;
            case 4:
                e39Var.getClass();
                e39Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e39Var.F = true;
                hh3 hh3Var5 = e39Var.H;
                if (hh3Var5 != null) {
                    hh3Var5.invalidate();
                    break;
                }
                break;
            case 5:
                e39Var.getClass();
                e39Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e39Var.F = false;
                hh3 hh3Var6 = e39Var.H;
                if (hh3Var6 != null) {
                    hh3Var6.invalidate();
                    break;
                }
                break;
            case 6:
                e39Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hh3 hh3Var7 = e39Var.H;
                if (hh3Var7 != null) {
                    hh3Var7.invalidate();
                }
                mn0 mn0Var = e39Var.I;
                if (mn0Var != null) {
                    mn0Var.invalidate();
                    break;
                }
                break;
            default:
                e39Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hh3 hh3Var8 = e39Var.H;
                if (hh3Var8 != null) {
                    hh3Var8.invalidate();
                }
                mn0 mn0Var2 = e39Var.I;
                if (mn0Var2 != null) {
                    mn0Var2.invalidate();
                    break;
                }
                break;
        }
    }
}
