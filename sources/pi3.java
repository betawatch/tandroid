// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yi3 b;

    public /* synthetic */ pi3(yi3 yi3Var, byte b) {
        this.a = b;
        this.b = yi3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yi3 yi3Var = this.b;
        switch (b) {
            case 0:
                yi3Var.Z3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yi3Var.invalidate();
                break;
            case 1:
                yi3Var.a4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yi3Var.invalidate();
                break;
            default:
                yi3Var.C4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yi3Var.invalidate();
                break;
        }
    }
}
