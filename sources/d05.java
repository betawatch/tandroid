// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d05 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g05 b;

    public /* synthetic */ d05(g05 g05Var, byte b) {
        this.a = b;
        this.b = g05Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        g05 g05Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g05Var.R = floatValue;
                g05Var.d(or2.f(floatValue, g05Var.P[2], g05Var.Q[2]));
                g05Var.n.setTextColor(or2.f(g05Var.R, g05Var.P[3], g05Var.Q[3]));
                int[] iArr = g05Var.P;
                int f = or2.f(0.25f, iArr[1], iArr[2]);
                int[] iArr2 = g05Var.Q;
                int f2 = or2.f(g05Var.R, f, or2.f(0.25f, iArr2[1], iArr2[2]));
                GradientDrawable gradientDrawable = g05Var.r;
                if (gradientDrawable != null) {
                    gradientDrawable.setColor(f2);
                }
                bg9[] bg9VarArr = g05Var.I;
                if (bg9VarArr != null) {
                    for (bg9 bg9Var : bg9VarArr) {
                        l8c.G1(bg9Var.getBackground(), f2, false);
                    }
                }
                g05Var.invalidate();
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g05Var.y = floatValue2;
                g05Var.h.setTranslationY(g05Var.x + floatValue2);
                g05Var.n.setTranslationY(floatValue2);
                g05Var.invalidate();
                break;
            case 2:
                g05Var.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g05Var.invalidate();
                break;
            default:
                g05Var.c0 = y50.y((float) Math.pow((r6 * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                g05Var.invalidate();
                break;
        }
    }
}
