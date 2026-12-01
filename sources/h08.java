// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h08 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m18 b;

    public /* synthetic */ h08(m18 m18Var, byte b) {
        this.a = b;
        this.b = m18Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        m18 m18Var = this.b;
        switch (b) {
            case 0:
                m18Var.j2.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                m18Var.j2.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m18Var.R1 = floatValue;
                m18Var.P1.setTransitionProgress(floatValue);
                break;
        }
    }
}
