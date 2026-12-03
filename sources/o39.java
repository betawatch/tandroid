// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o39 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q39 b;

    public /* synthetic */ o39(q39 q39Var, byte b) {
        this.a = b;
        this.b = q39Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        q39 q39Var = this.b;
        switch (b) {
            case 0:
                q39Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nh3 nh3Var = q39Var.H;
                if (nh3Var != null) {
                    nh3Var.invalidate();
                    break;
                }
                break;
            case 1:
                q39Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nh3 nh3Var2 = q39Var.H;
                if (nh3Var2 != null) {
                    nh3Var2.invalidate();
                    break;
                }
                break;
            case 2:
                q39Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nh3 nh3Var3 = q39Var.H;
                if (nh3Var3 != null) {
                    nh3Var3.invalidate();
                    break;
                }
                break;
            case 3:
                q39Var.getClass();
                q39Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                nh3 nh3Var4 = q39Var.H;
                if (nh3Var4 != null) {
                    nh3Var4.invalidate();
                    break;
                }
                break;
            case 4:
                q39Var.getClass();
                q39Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q39Var.F = true;
                nh3 nh3Var5 = q39Var.H;
                if (nh3Var5 != null) {
                    nh3Var5.invalidate();
                    break;
                }
                break;
            case 5:
                q39Var.getClass();
                q39Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q39Var.F = false;
                nh3 nh3Var6 = q39Var.H;
                if (nh3Var6 != null) {
                    nh3Var6.invalidate();
                    break;
                }
                break;
            case 6:
                q39Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nh3 nh3Var7 = q39Var.H;
                if (nh3Var7 != null) {
                    nh3Var7.invalidate();
                }
                qm0 qm0Var = q39Var.I;
                if (qm0Var != null) {
                    qm0Var.invalidate();
                    break;
                }
                break;
            default:
                q39Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nh3 nh3Var8 = q39Var.H;
                if (nh3Var8 != null) {
                    nh3Var8.invalidate();
                }
                qm0 qm0Var2 = q39Var.I;
                if (qm0Var2 != null) {
                    qm0Var2.invalidate();
                    break;
                }
                break;
        }
    }
}
