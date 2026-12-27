// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sq5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uq5 b;

    public /* synthetic */ sq5(uq5 uq5Var, byte b) {
        this.a = b;
        this.b = uq5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        yx1 yx1Var;
        cw cwVar;
        byte b = this.a;
        uq5 uq5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uq5Var.x = floatValue;
                uq5Var.e.setTranslationY(floatValue * an.M(48.0f));
                uq5Var.e.setPadding(0, 0, 0, (int) (uq5Var.x * an.M(48.0f)));
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uq5Var.I = floatValue2;
                uq5Var.n.setScaleX(an.V1(0.95f, 1.0f, floatValue2));
                uq5Var.n.setScaleY(an.V1(0.95f, 1.0f, uq5Var.I));
                zt1 zt1Var = uq5Var.f;
                if (zt1Var != null && (yx1Var = zt1Var.a) != null && (cwVar = yx1Var.e4) != null) {
                    cwVar.setScaleX(an.V1(1.0f, 0.95f, uq5Var.I));
                    uq5Var.f.a.e4.setScaleY(an.V1(1.0f, 0.95f, uq5Var.I));
                }
                uq5Var.h.setAlpha(uq5Var.I);
                break;
        }
    }
}
