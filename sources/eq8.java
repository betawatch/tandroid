// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eq8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nq8 b;

    public /* synthetic */ eq8(nq8 nq8Var, byte b) {
        this.a = b;
        this.b = nq8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nq8 nq8Var = this.b;
        switch (b) {
            case 0:
                nq8Var.S.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                nq8Var.S.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
