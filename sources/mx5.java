// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mx5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s b;

    public /* synthetic */ mx5(s sVar, byte b) {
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
                qx5 qx5Var = sVar.F2;
                if (qx5Var != null) {
                    qx5Var.invalidate();
                    break;
                }
                break;
            case 2:
                sVar.C2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = nm.M(3.0f);
                GradientDrawable gradientDrawable = sVar.E2;
                gp4 gp4Var = sVar.M;
                gradientDrawable.setBounds(M, M, gp4Var.getWidth() - M, gp4Var.getHeight() - M);
                sVar.E2.setAlpha((int) (sVar.C2 * 255.0f));
                gp4Var.invalidate();
                break;
            case 3:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sVar.D0 = floatValue2;
                ox9 ox9Var = sVar.V;
                if (ox9Var != null) {
                    ox9Var.G(floatValue2);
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
                rw9 rw9Var = sVar.y;
                rw9Var.setArcFade(floatValue3);
                rw9Var.setArcReveal((sVar.y2 * 0.3f) + 0.7f);
                break;
            default:
                sVar.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue() * sVar.getMeasuredHeight() * 0.5f;
                sVar.f0();
                break;
        }
    }
}
