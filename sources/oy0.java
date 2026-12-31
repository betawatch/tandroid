// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class oy0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qy0 b;

    public /* synthetic */ oy0(qy0 qy0Var, byte b) {
        this.a = b;
        this.b = qy0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qy0 qy0Var = this.b;
        switch (b) {
            case 0:
                sy0 sy0Var = qy0Var.K;
                sy0Var.b.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                sy0Var.b0();
                sy0Var.j0(sy0Var.b.getTranslationY());
                qy0Var.invalidate();
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qy0Var.H = floatValue;
                sy0 sy0Var2 = qy0Var.K;
                sy0Var2.b.setTranslationX(floatValue);
                sy0Var2.c.invalidate();
                break;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qy0Var.H = floatValue2;
                sy0 sy0Var3 = qy0Var.K;
                sy0Var3.b.setTranslationX(floatValue2);
                sy0Var3.c.invalidate();
                break;
            case 3:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sy0 sy0Var4 = qy0Var.K;
                sy0Var4.b0.setAlpha(sy0Var4.q0 ? (int) (sy0Var4.r0 * floatValue3) : 0);
                break;
            default:
                sy0 sy0Var5 = qy0Var.K;
                jy0 jy0Var = sy0Var5.c;
                if (jy0Var != null) {
                    jy0Var.invalidate();
                }
                sy0Var5.b0();
                break;
        }
    }
}
