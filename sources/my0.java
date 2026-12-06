// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class my0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oy0 b;

    public /* synthetic */ my0(oy0 oy0Var, byte b) {
        this.a = b;
        this.b = oy0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        oy0 oy0Var = this.b;
        switch (b) {
            case 0:
                qy0 qy0Var = oy0Var.H;
                qy0Var.b.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                qy0Var.b0();
                qy0Var.j0(qy0Var.b.getTranslationY());
                oy0Var.invalidate();
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oy0Var.E = floatValue;
                qy0 qy0Var2 = oy0Var.H;
                qy0Var2.b.setTranslationX(floatValue);
                qy0Var2.c.invalidate();
                break;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oy0Var.E = floatValue2;
                qy0 qy0Var3 = oy0Var.H;
                qy0Var3.b.setTranslationX(floatValue2);
                qy0Var3.c.invalidate();
                break;
            case 3:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qy0 qy0Var4 = oy0Var.H;
                qy0Var4.Y.setAlpha(qy0Var4.n0 ? (int) (qy0Var4.o0 * floatValue3) : 0);
                break;
            default:
                qy0 qy0Var5 = oy0Var.H;
                hy0 hy0Var = qy0Var5.c;
                if (hy0Var != null) {
                    hy0Var.invalidate();
                }
                qy0Var5.b0();
                break;
        }
    }
}
