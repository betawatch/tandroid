// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iz0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pz0 b;

    public /* synthetic */ iz0(pz0 pz0Var, byte b) {
        this.a = b;
        this.b = pz0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pz0 pz0Var = this.b;
        switch (b) {
            case 0:
                pz0Var.W = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pz0Var.invalidate();
                break;
            case 1:
                pz0Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            default:
                pz0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pz0Var.invalidate();
                break;
        }
    }
}
