// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f79 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h79 b;

    public /* synthetic */ f79(h79 h79Var, byte b) {
        this.a = b;
        this.b = h79Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        h79 h79Var = this.b;
        switch (b) {
            case 0:
                h79Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ji3 ji3Var = h79Var.H;
                if (ji3Var != null) {
                    ji3Var.invalidate();
                    break;
                }
                break;
            case 1:
                h79Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ji3 ji3Var2 = h79Var.H;
                if (ji3Var2 != null) {
                    ji3Var2.invalidate();
                    break;
                }
                break;
            case 2:
                h79Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ji3 ji3Var3 = h79Var.H;
                if (ji3Var3 != null) {
                    ji3Var3.invalidate();
                    break;
                }
                break;
            case 3:
                h79Var.getClass();
                h79Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ji3 ji3Var4 = h79Var.H;
                if (ji3Var4 != null) {
                    ji3Var4.invalidate();
                    break;
                }
                break;
            case 4:
                h79Var.getClass();
                h79Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h79Var.F = true;
                ji3 ji3Var5 = h79Var.H;
                if (ji3Var5 != null) {
                    ji3Var5.invalidate();
                    break;
                }
                break;
            case 5:
                h79Var.getClass();
                h79Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h79Var.F = false;
                ji3 ji3Var6 = h79Var.H;
                if (ji3Var6 != null) {
                    ji3Var6.invalidate();
                    break;
                }
                break;
            case 6:
                h79Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ji3 ji3Var7 = h79Var.H;
                if (ji3Var7 != null) {
                    ji3Var7.invalidate();
                }
                bn0 bn0Var = h79Var.I;
                if (bn0Var != null) {
                    bn0Var.invalidate();
                    break;
                }
                break;
            default:
                h79Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ji3 ji3Var8 = h79Var.H;
                if (ji3Var8 != null) {
                    ji3Var8.invalidate();
                }
                bn0 bn0Var2 = h79Var.I;
                if (bn0Var2 != null) {
                    bn0Var2.invalidate();
                    break;
                }
                break;
        }
    }
}
