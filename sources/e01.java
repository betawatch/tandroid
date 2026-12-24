// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e01 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g01 b;

    public /* synthetic */ e01(g01 g01Var, byte b) {
        this.a = b;
        this.b = g01Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        g01 g01Var = this.b;
        switch (b) {
            case 0:
                i01 i01Var = g01Var.K;
                i01Var.b.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                i01Var.b0();
                i01Var.j0(i01Var.b.getTranslationY());
                g01Var.invalidate();
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g01Var.H = floatValue;
                i01 i01Var2 = g01Var.K;
                i01Var2.b.setTranslationX(floatValue);
                i01Var2.c.invalidate();
                break;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g01Var.H = floatValue2;
                i01 i01Var3 = g01Var.K;
                i01Var3.b.setTranslationX(floatValue2);
                i01Var3.c.invalidate();
                break;
            case 3:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i01 i01Var4 = g01Var.K;
                i01Var4.b0.setAlpha(i01Var4.q0 ? (int) (i01Var4.r0 * floatValue3) : 0);
                break;
            default:
                i01 i01Var5 = g01Var.K;
                zz0 zz0Var = i01Var5.c;
                if (zz0Var != null) {
                    zz0Var.invalidate();
                }
                i01Var5.b0();
                break;
        }
    }
}
