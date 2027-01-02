// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tz8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vz8 b;

    public /* synthetic */ tz8(vz8 vz8Var, byte b) {
        this.a = b;
        this.b = vz8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vz8 vz8Var = this.b;
        switch (b) {
            case 0:
                vz8Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fg3 fg3Var = vz8Var.H;
                if (fg3Var != null) {
                    fg3Var.invalidate();
                    break;
                }
                break;
            case 1:
                vz8Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fg3 fg3Var2 = vz8Var.H;
                if (fg3Var2 != null) {
                    fg3Var2.invalidate();
                    break;
                }
                break;
            case 2:
                vz8Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fg3 fg3Var3 = vz8Var.H;
                if (fg3Var3 != null) {
                    fg3Var3.invalidate();
                    break;
                }
                break;
            case 3:
                vz8Var.getClass();
                vz8Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                fg3 fg3Var4 = vz8Var.H;
                if (fg3Var4 != null) {
                    fg3Var4.invalidate();
                    break;
                }
                break;
            case 4:
                vz8Var.getClass();
                vz8Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vz8Var.F = true;
                fg3 fg3Var5 = vz8Var.H;
                if (fg3Var5 != null) {
                    fg3Var5.invalidate();
                    break;
                }
                break;
            case 5:
                vz8Var.getClass();
                vz8Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vz8Var.F = false;
                fg3 fg3Var6 = vz8Var.H;
                if (fg3Var6 != null) {
                    fg3Var6.invalidate();
                    break;
                }
                break;
            case 6:
                vz8Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fg3 fg3Var7 = vz8Var.H;
                if (fg3Var7 != null) {
                    fg3Var7.invalidate();
                }
                jn0 jn0Var = vz8Var.I;
                if (jn0Var != null) {
                    jn0Var.invalidate();
                    break;
                }
                break;
            default:
                vz8Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fg3 fg3Var8 = vz8Var.H;
                if (fg3Var8 != null) {
                    fg3Var8.invalidate();
                }
                jn0 jn0Var2 = vz8Var.I;
                if (jn0Var2 != null) {
                    jn0Var2.invalidate();
                    break;
                }
                break;
        }
    }
}
