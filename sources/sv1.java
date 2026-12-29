// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class sv1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bp7 b;

    public /* synthetic */ sv1(bp7 bp7Var, byte b) {
        this.a = b;
        this.b = bp7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bp7 bp7Var = this.b;
        switch (b) {
            case 0:
                bp7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                bp7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                bp7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
