// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class il5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kl5 b;

    public /* synthetic */ il5(kl5 kl5Var, byte b) {
        this.a = b;
        this.b = kl5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        wh1 wh1Var;
        ov ovVar;
        byte b = this.a;
        kl5 kl5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kl5Var.x = floatValue;
                kl5Var.e.setTranslationY(floatValue * nm.M(48.0f));
                kl5Var.e.setPadding(0, 0, 0, (int) (kl5Var.x * nm.M(48.0f)));
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kl5Var.I = floatValue2;
                kl5Var.n.setScaleX(nm.V1(0.95f, 1.0f, floatValue2));
                kl5Var.n.setScaleY(nm.V1(0.95f, 1.0f, kl5Var.I));
                ps1 ps1Var = kl5Var.f;
                if (ps1Var != null && (wh1Var = ps1Var.a) != null && (ovVar = wh1Var.e4) != null) {
                    ovVar.setScaleX(nm.V1(1.0f, 0.95f, kl5Var.I));
                    kl5Var.f.a.e4.setScaleY(nm.V1(1.0f, 0.95f, kl5Var.I));
                }
                kl5Var.h.setAlpha(kl5Var.I);
                break;
        }
    }
}
