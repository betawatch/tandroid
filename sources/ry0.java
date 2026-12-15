// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ry0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ty0 b;

    public /* synthetic */ ry0(ty0 ty0Var, byte b) {
        this.a = b;
        this.b = ty0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ty0 ty0Var = this.b;
        switch (b) {
            case 0:
                vy0 vy0Var = ty0Var.H;
                vy0Var.b.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                vy0Var.b0();
                vy0Var.j0(vy0Var.b.getTranslationY());
                ty0Var.invalidate();
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ty0Var.E = floatValue;
                vy0 vy0Var2 = ty0Var.H;
                vy0Var2.b.setTranslationX(floatValue);
                vy0Var2.c.invalidate();
                break;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ty0Var.E = floatValue2;
                vy0 vy0Var3 = ty0Var.H;
                vy0Var3.b.setTranslationX(floatValue2);
                vy0Var3.c.invalidate();
                break;
            case 3:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vy0 vy0Var4 = ty0Var.H;
                vy0Var4.Y.setAlpha(vy0Var4.n0 ? (int) (vy0Var4.o0 * floatValue3) : 0);
                break;
            default:
                vy0 vy0Var5 = ty0Var.H;
                my0 my0Var = vy0Var5.c;
                if (my0Var != null) {
                    my0Var.invalidate();
                }
                vy0Var5.b0();
                break;
        }
    }
}
