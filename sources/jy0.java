// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jy0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ly0 b;

    public /* synthetic */ jy0(ly0 ly0Var, byte b) {
        this.a = b;
        this.b = ly0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ly0 ly0Var = this.b;
        switch (b) {
            case 0:
                ny0 ny0Var = ly0Var.K;
                ny0Var.b.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ny0Var.b0();
                ny0Var.k0(ny0Var.b.getTranslationY());
                ly0Var.invalidate();
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ly0Var.H = floatValue;
                ny0 ny0Var2 = ly0Var.K;
                ny0Var2.b.setTranslationX(floatValue);
                ny0Var2.c.invalidate();
                break;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ly0Var.H = floatValue2;
                ny0 ny0Var3 = ly0Var.K;
                ny0Var3.b.setTranslationX(floatValue2);
                ny0Var3.c.invalidate();
                break;
            case 3:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ny0 ny0Var4 = ly0Var.K;
                ny0Var4.b0.setAlpha(ny0Var4.q0 ? (int) (ny0Var4.r0 * floatValue3) : 0);
                break;
            default:
                ny0 ny0Var5 = ly0Var.K;
                ey0 ey0Var = ny0Var5.c;
                if (ey0Var != null) {
                    ey0Var.invalidate();
                }
                ny0Var5.b0();
                break;
        }
    }
}
