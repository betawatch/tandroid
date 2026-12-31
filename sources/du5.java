// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class du5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s b;

    public /* synthetic */ du5(s sVar, byte b) {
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
                hu5 hu5Var = sVar.G2;
                if (hu5Var != null) {
                    hu5Var.invalidate();
                    break;
                }
                break;
            case 2:
                sVar.D2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = pm.M(3.0f);
                GradientDrawable gradientDrawable = sVar.F2;
                vm4 vm4Var = sVar.N;
                gradientDrawable.setBounds(M, M, vm4Var.getWidth() - M, vm4Var.getHeight() - M);
                sVar.F2.setAlpha((int) (sVar.D2 * 255.0f));
                vm4Var.invalidate();
                break;
            case 3:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sVar.E0 = floatValue2;
                kt9 kt9Var = sVar.W;
                if (kt9Var != null) {
                    kt9Var.G(floatValue2);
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
                ms9 ms9Var = sVar.H;
                ms9Var.setArcFade(floatValue3);
                ms9Var.setArcReveal((sVar.z2 * 0.3f) + 0.7f);
                break;
            default:
                sVar.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue() * sVar.getMeasuredHeight() * 0.5f;
                sVar.f0();
                break;
        }
    }
}
