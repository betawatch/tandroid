// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class fk3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an3 b;

    public /* synthetic */ fk3(an3 an3Var, byte b) {
        this.a = b;
        this.b = an3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        an3 an3Var = this.b;
        switch (b) {
            case 0:
                an3Var.b5(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                an3Var.h5(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                an3Var.f5(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
