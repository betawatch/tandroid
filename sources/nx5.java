// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class nx5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s b;

    public /* synthetic */ nx5(s sVar, byte b) {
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
                rx5 rx5Var = sVar.G2;
                if (rx5Var != null) {
                    rx5Var.invalidate();
                    break;
                }
                break;
            case 2:
                sVar.D2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = nm.M(3.0f);
                GradientDrawable gradientDrawable = sVar.F2;
                hp4 hp4Var = sVar.N;
                gradientDrawable.setBounds(M, M, hp4Var.getWidth() - M, hp4Var.getHeight() - M);
                sVar.F2.setAlpha((int) (sVar.D2 * 255.0f));
                hp4Var.invalidate();
                break;
            case 3:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sVar.E0 = floatValue2;
                iz9 iz9Var = sVar.W;
                if (iz9Var != null) {
                    iz9Var.G(floatValue2);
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
                ly9 ly9Var = sVar.H;
                ly9Var.setArcFade(floatValue3);
                ly9Var.setArcReveal((sVar.z2 * 0.3f) + 0.7f);
                break;
            default:
                sVar.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue() * sVar.getMeasuredHeight() * 0.5f;
                sVar.f0();
                break;
        }
    }
}
