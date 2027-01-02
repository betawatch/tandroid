// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qr4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sr4 b;

    public /* synthetic */ qr4(sr4 sr4Var, byte b) {
        this.a = b;
        this.b = sr4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sr4 sr4Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sr4Var.R = floatValue;
                sr4Var.d(im2.f(floatValue, sr4Var.P[2], sr4Var.Q[2]));
                sr4Var.n.setTextColor(im2.f(sr4Var.R, sr4Var.P[3], sr4Var.Q[3]));
                int[] iArr = sr4Var.P;
                int f = im2.f(0.25f, iArr[1], iArr[2]);
                int[] iArr2 = sr4Var.Q;
                int f2 = im2.f(sr4Var.R, f, im2.f(0.25f, iArr2[1], iArr2[2]));
                GradientDrawable gradientDrawable = sr4Var.r;
                if (gradientDrawable != null) {
                    gradientDrawable.setColor(f2);
                }
                zz8[] zz8VarArr = sr4Var.I;
                if (zz8VarArr != null) {
                    for (zz8 zz8Var : zz8VarArr) {
                        eve.G1(zz8Var.getBackground(), f2, false);
                    }
                }
                sr4Var.invalidate();
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sr4Var.y = floatValue2;
                sr4Var.h.setTranslationY(sr4Var.x + floatValue2);
                sr4Var.n.setTranslationY(floatValue2);
                sr4Var.invalidate();
                break;
            case 2:
                sr4Var.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sr4Var.invalidate();
                break;
            default:
                sr4Var.c0 = b50.y((float) Math.pow((r6 * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                sr4Var.invalidate();
                break;
        }
    }
}
