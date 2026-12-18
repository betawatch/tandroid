// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class de9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fe9 b;

    public /* synthetic */ de9(fe9 fe9Var, byte b) {
        this.a = b;
        this.b = fe9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fe9 fe9Var = this.b;
        switch (b) {
            case 0:
                fe9Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yk3 yk3Var = fe9Var.H;
                if (yk3Var != null) {
                    yk3Var.invalidate();
                    break;
                }
                break;
            case 1:
                fe9Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yk3 yk3Var2 = fe9Var.H;
                if (yk3Var2 != null) {
                    yk3Var2.invalidate();
                    break;
                }
                break;
            case 2:
                fe9Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yk3 yk3Var3 = fe9Var.H;
                if (yk3Var3 != null) {
                    yk3Var3.invalidate();
                    break;
                }
                break;
            case 3:
                fe9Var.getClass();
                fe9Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                yk3 yk3Var4 = fe9Var.H;
                if (yk3Var4 != null) {
                    yk3Var4.invalidate();
                    break;
                }
                break;
            case 4:
                fe9Var.getClass();
                fe9Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fe9Var.F = true;
                yk3 yk3Var5 = fe9Var.H;
                if (yk3Var5 != null) {
                    yk3Var5.invalidate();
                    break;
                }
                break;
            case 5:
                fe9Var.getClass();
                fe9Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fe9Var.F = false;
                yk3 yk3Var6 = fe9Var.H;
                if (yk3Var6 != null) {
                    yk3Var6.invalidate();
                    break;
                }
                break;
            case 6:
                fe9Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yk3 yk3Var7 = fe9Var.H;
                if (yk3Var7 != null) {
                    yk3Var7.invalidate();
                }
                sn0 sn0Var = fe9Var.I;
                if (sn0Var != null) {
                    sn0Var.invalidate();
                    break;
                }
                break;
            default:
                fe9Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yk3 yk3Var8 = fe9Var.H;
                if (yk3Var8 != null) {
                    yk3Var8.invalidate();
                }
                sn0 sn0Var2 = fe9Var.I;
                if (sn0Var2 != null) {
                    sn0Var2.invalidate();
                    break;
                }
                break;
        }
    }
}
