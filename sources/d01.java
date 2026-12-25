// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class d01 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f01 b;

    public /* synthetic */ d01(f01 f01Var, byte b) {
        this.a = b;
        this.b = f01Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        f01 f01Var = this.b;
        switch (b) {
            case 0:
                h01 h01Var = f01Var.K;
                h01Var.b.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                h01Var.b0();
                h01Var.j0(h01Var.b.getTranslationY());
                f01Var.invalidate();
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f01Var.H = floatValue;
                h01 h01Var2 = f01Var.K;
                h01Var2.b.setTranslationX(floatValue);
                h01Var2.c.invalidate();
                break;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f01Var.H = floatValue2;
                h01 h01Var3 = f01Var.K;
                h01Var3.b.setTranslationX(floatValue2);
                h01Var3.c.invalidate();
                break;
            case 3:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h01 h01Var4 = f01Var.K;
                h01Var4.b0.setAlpha(h01Var4.q0 ? (int) (h01Var4.r0 * floatValue3) : 0);
                break;
            default:
                h01 h01Var5 = f01Var.K;
                yz0 yz0Var = h01Var5.c;
                if (yz0Var != null) {
                    yz0Var.invalidate();
                }
                h01Var5.b0();
                break;
        }
    }
}
