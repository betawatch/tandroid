// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b36 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s b;

    public /* synthetic */ b36(s sVar, byte b) {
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
                f36 f36Var = sVar.F2;
                if (f36Var != null) {
                    f36Var.invalidate();
                    break;
                }
                break;
            case 2:
                sVar.C2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = an.M(3.0f);
                GradientDrawable gradientDrawable = sVar.E2;
                et4 et4Var = sVar.M;
                gradientDrawable.setBounds(M, M, et4Var.getWidth() - M, et4Var.getHeight() - M);
                sVar.E2.setAlpha((int) (sVar.C2 * 255.0f));
                et4Var.invalidate();
                break;
            case 3:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sVar.D0 = floatValue2;
                y6a y6aVar = sVar.V;
                if (y6aVar != null) {
                    y6aVar.G(floatValue2);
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
                z5a z5aVar = sVar.y;
                z5aVar.setArcFade(floatValue3);
                z5aVar.setArcReveal((sVar.y2 * 0.3f) + 0.7f);
                break;
            default:
                sVar.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue() * sVar.getMeasuredHeight() * 0.5f;
                sVar.f0();
                break;
        }
    }
}
