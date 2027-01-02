// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class es5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s b;

    public /* synthetic */ es5(s sVar, byte b) {
        this.a = b;
        this.b = sVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        s sVar = this.b;
        switch (b) {
            case 0:
                sVar.H.setArcReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sVar.J2 = floatValue;
                sVar.N.setAlpha(floatValue > 0.01f ? 0.0f : 1.0f);
                is5 is5Var = sVar.G2;
                if (is5Var != null) {
                    is5Var.invalidate();
                    break;
                }
                break;
            case 2:
                sVar.D2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = pm.M(3.0f);
                GradientDrawable gradientDrawable = sVar.F2;
                bl4 bl4Var = sVar.N;
                gradientDrawable.setBounds(M, M, bl4Var.getWidth() - M, bl4Var.getHeight() - M);
                sVar.F2.setAlpha((int) (sVar.D2 * 255.0f));
                bl4Var.invalidate();
                break;
            case 3:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sVar.E0 = floatValue2;
                bp9 bp9Var = sVar.W;
                if (bp9Var != null) {
                    bp9Var.G(floatValue2);
                    break;
                }
                break;
            case 4:
                sVar.H.setArcReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 5:
                sVar.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sVar.z2 = floatValue3;
                do9 do9Var = sVar.H;
                do9Var.setArcFade(floatValue3);
                do9Var.setArcReveal((sVar.z2 * 0.3f) + 0.7f);
                break;
            default:
                sVar.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue() * sVar.getMeasuredHeight() * 0.5f;
                sVar.f0();
                break;
        }
    }
}
