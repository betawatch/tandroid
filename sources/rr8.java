// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class rr8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ as8 b;

    public /* synthetic */ rr8(as8 as8Var, byte b) {
        this.a = b;
        this.b = as8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        as8 as8Var = this.b;
        switch (b) {
            case 0:
                as8Var.V.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                as8Var.V.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
