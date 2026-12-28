// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s69 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u69 b;

    public /* synthetic */ s69(u69 u69Var, byte b) {
        this.a = b;
        this.b = u69Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u69 u69Var = this.b;
        switch (b) {
            case 0:
                u69Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xi3 xi3Var = u69Var.H;
                if (xi3Var != null) {
                    xi3Var.invalidate();
                    break;
                }
                break;
            case 1:
                u69Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xi3 xi3Var2 = u69Var.H;
                if (xi3Var2 != null) {
                    xi3Var2.invalidate();
                    break;
                }
                break;
            case 2:
                u69Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xi3 xi3Var3 = u69Var.H;
                if (xi3Var3 != null) {
                    xi3Var3.invalidate();
                    break;
                }
                break;
            case 3:
                u69Var.getClass();
                u69Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                xi3 xi3Var4 = u69Var.H;
                if (xi3Var4 != null) {
                    xi3Var4.invalidate();
                    break;
                }
                break;
            case 4:
                u69Var.getClass();
                u69Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u69Var.F = true;
                xi3 xi3Var5 = u69Var.H;
                if (xi3Var5 != null) {
                    xi3Var5.invalidate();
                    break;
                }
                break;
            case 5:
                u69Var.getClass();
                u69Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u69Var.F = false;
                xi3 xi3Var6 = u69Var.H;
                if (xi3Var6 != null) {
                    xi3Var6.invalidate();
                    break;
                }
                break;
            case 6:
                u69Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xi3 xi3Var7 = u69Var.H;
                if (xi3Var7 != null) {
                    xi3Var7.invalidate();
                }
                sn0 sn0Var = u69Var.I;
                if (sn0Var != null) {
                    sn0Var.invalidate();
                    break;
                }
                break;
            default:
                u69Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xi3 xi3Var8 = u69Var.H;
                if (xi3Var8 != null) {
                    xi3Var8.invalidate();
                }
                sn0 sn0Var2 = u69Var.I;
                if (sn0Var2 != null) {
                    sn0Var2.invalidate();
                    break;
                }
                break;
        }
    }
}
