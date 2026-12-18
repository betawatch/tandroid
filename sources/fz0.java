// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fz0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hz0 b;

    public /* synthetic */ fz0(hz0 hz0Var, byte b) {
        this.a = b;
        this.b = hz0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hz0 hz0Var = this.b;
        switch (b) {
            case 0:
                jz0 jz0Var = hz0Var.K;
                jz0Var.b.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                jz0Var.a0();
                jz0Var.i0(jz0Var.b.getTranslationY());
                hz0Var.invalidate();
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hz0Var.H = floatValue;
                jz0 jz0Var2 = hz0Var.K;
                jz0Var2.b.setTranslationX(floatValue);
                jz0Var2.c.invalidate();
                break;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hz0Var.H = floatValue2;
                jz0 jz0Var3 = hz0Var.K;
                jz0Var3.b.setTranslationX(floatValue2);
                jz0Var3.c.invalidate();
                break;
            case 3:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jz0 jz0Var4 = hz0Var.K;
                jz0Var4.b0.setAlpha(jz0Var4.q0 ? (int) (jz0Var4.r0 * floatValue3) : 0);
                break;
            default:
                jz0 jz0Var5 = hz0Var.K;
                az0 az0Var = jz0Var5.c;
                if (az0Var != null) {
                    az0Var.invalidate();
                }
                jz0Var5.a0();
                break;
        }
    }
}
