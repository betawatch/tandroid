// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k36 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s b;

    public /* synthetic */ k36(s sVar, byte b) {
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
                o36 o36Var = sVar.z2;
                if (o36Var != null) {
                    o36Var.invalidate();
                    break;
                }
                break;
            case 2:
                sVar.w2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = cn.M(3.0f);
                GradientDrawable gradientDrawable = sVar.y2;
                lt4 lt4Var = sVar.M;
                gradientDrawable.setBounds(M, M, lt4Var.getWidth() - M, lt4Var.getHeight() - M);
                sVar.y2.setAlpha((int) (sVar.w2 * 255.0f));
                lt4Var.invalidate();
                break;
            case 3:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sVar.D0 = floatValue2;
                f7a f7aVar = sVar.V;
                if (f7aVar != null) {
                    f7aVar.E(floatValue2);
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
                i6a i6aVar = sVar.y;
                i6aVar.setArcFade(floatValue3);
                i6aVar.setArcReveal((sVar.s2 * 0.3f) + 0.7f);
                break;
        }
    }
}
