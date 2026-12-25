// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class g36 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s b;

    public /* synthetic */ g36(s sVar, byte b) {
        this.a = b;
        this.b = sVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        s sVar = this.b;
        switch (b) {
            case 0:
                sVar.y.setArcReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sVar.I2 = floatValue;
                sVar.M.setAlpha(floatValue > 0.01f ? 0.0f : 1.0f);
                k36 k36Var = sVar.F2;
                if (k36Var != null) {
                    k36Var.invalidate();
                    break;
                }
                break;
            case 2:
                sVar.C2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = cn.M(3.0f);
                GradientDrawable gradientDrawable = sVar.E2;
                jt4 jt4Var = sVar.M;
                gradientDrawable.setBounds(M, M, jt4Var.getWidth() - M, jt4Var.getHeight() - M);
                sVar.E2.setAlpha((int) (sVar.C2 * 255.0f));
                jt4Var.invalidate();
                break;
            case 3:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sVar.D0 = floatValue2;
                f6a f6aVar = sVar.V;
                if (f6aVar != null) {
                    f6aVar.G(floatValue2);
                    break;
                }
                break;
            case 4:
                sVar.y.setArcReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 5:
                sVar.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sVar.y2 = floatValue3;
                h5a h5aVar = sVar.y;
                h5aVar.setArcFade(floatValue3);
                h5aVar.setArcReveal((sVar.y2 * 0.3f) + 0.7f);
                break;
            default:
                sVar.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue() * sVar.getMeasuredHeight() * 0.5f;
                sVar.f0();
                break;
        }
    }
}
