// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k09 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m09 b;

    public /* synthetic */ k09(m09 m09Var, byte b) {
        this.a = b;
        this.b = m09Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        m09 m09Var = this.b;
        switch (b) {
            case 0:
                m09Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xf3 xf3Var = m09Var.H;
                if (xf3Var != null) {
                    xf3Var.invalidate();
                    break;
                }
                break;
            case 1:
                m09Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xf3 xf3Var2 = m09Var.H;
                if (xf3Var2 != null) {
                    xf3Var2.invalidate();
                    break;
                }
                break;
            case 2:
                m09Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xf3 xf3Var3 = m09Var.H;
                if (xf3Var3 != null) {
                    xf3Var3.invalidate();
                    break;
                }
                break;
            case 3:
                m09Var.getClass();
                m09Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                xf3 xf3Var4 = m09Var.H;
                if (xf3Var4 != null) {
                    xf3Var4.invalidate();
                    break;
                }
                break;
            case 4:
                m09Var.getClass();
                m09Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m09Var.F = true;
                xf3 xf3Var5 = m09Var.H;
                if (xf3Var5 != null) {
                    xf3Var5.invalidate();
                    break;
                }
                break;
            case 5:
                m09Var.getClass();
                m09Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m09Var.F = false;
                xf3 xf3Var6 = m09Var.H;
                if (xf3Var6 != null) {
                    xf3Var6.invalidate();
                    break;
                }
                break;
            case 6:
                m09Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xf3 xf3Var7 = m09Var.H;
                if (xf3Var7 != null) {
                    xf3Var7.invalidate();
                }
                sl0 sl0Var = m09Var.I;
                if (sl0Var != null) {
                    sl0Var.invalidate();
                    break;
                }
                break;
            default:
                m09Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xf3 xf3Var8 = m09Var.H;
                if (xf3Var8 != null) {
                    xf3Var8.invalidate();
                }
                sl0 sl0Var2 = m09Var.I;
                if (sl0Var2 != null) {
                    sl0Var2.invalidate();
                    break;
                }
                break;
        }
    }
}
