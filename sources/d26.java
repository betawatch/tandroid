// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d26 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s b;

    public /* synthetic */ d26(s sVar, byte b) {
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
                sVar.C2 = floatValue;
                sVar.M.setAlpha(floatValue > 0.01f ? 0.0f : 1.0f);
                h26 h26Var = sVar.z2;
                if (h26Var != null) {
                    h26Var.invalidate();
                    break;
                }
                break;
            case 2:
                sVar.w2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = cm.M(3.0f);
                GradientDrawable gradientDrawable = sVar.y2;
                fs4 fs4Var = sVar.M;
                gradientDrawable.setBounds(M, M, fs4Var.getWidth() - M, fs4Var.getHeight() - M);
                sVar.y2.setAlpha((int) (sVar.w2 * 255.0f));
                fs4Var.invalidate();
                break;
            case 3:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sVar.D0 = floatValue2;
                r5a r5aVar = sVar.V;
                if (r5aVar != null) {
                    r5aVar.E(floatValue2);
                    break;
                }
                break;
            case 4:
                sVar.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue() * sVar.getMeasuredHeight() * 0.5f;
                sVar.c0();
                break;
            case 5:
                sVar.y.setArcReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                sVar.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sVar.s2 = floatValue3;
                t4a t4aVar = sVar.y;
                t4aVar.setArcFade(floatValue3);
                t4aVar.setArcReveal((sVar.s2 * 0.3f) + 0.7f);
                break;
        }
    }
}
