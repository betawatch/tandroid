// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class kt4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mt4 b;

    public /* synthetic */ kt4(mt4 mt4Var, byte b) {
        this.a = b;
        this.b = mt4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mt4 mt4Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mt4Var.R = floatValue;
                mt4Var.d(en2.f(floatValue, mt4Var.P[2], mt4Var.Q[2]));
                mt4Var.n.setTextColor(en2.f(mt4Var.R, mt4Var.P[3], mt4Var.Q[3]));
                int[] iArr = mt4Var.P;
                int f = en2.f(0.25f, iArr[1], iArr[2]);
                int[] iArr2 = mt4Var.Q;
                int f2 = en2.f(mt4Var.R, f, en2.f(0.25f, iArr2[1], iArr2[2]));
                GradientDrawable gradientDrawable = mt4Var.r;
                if (gradientDrawable != null) {
                    gradientDrawable.setColor(f2);
                }
                i39[] i39VarArr = mt4Var.I;
                if (i39VarArr != null) {
                    for (i39 i39Var : i39VarArr) {
                        ave.G1(i39Var.getBackground(), f2, false);
                    }
                }
                mt4Var.invalidate();
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mt4Var.y = floatValue2;
                mt4Var.h.setTranslationY(mt4Var.x + floatValue2);
                mt4Var.n.setTranslationY(floatValue2);
                mt4Var.invalidate();
                break;
            case 2:
                mt4Var.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mt4Var.invalidate();
                break;
            default:
                mt4Var.c0 = c50.y((float) Math.pow((r6 * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                mt4Var.invalidate();
                break;
        }
    }
}
