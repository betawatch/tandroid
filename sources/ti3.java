// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ti3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sl3 b;

    public /* synthetic */ ti3(sl3 sl3Var, byte b) {
        this.a = b;
        this.b = sl3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sl3 sl3Var = this.b;
        switch (b) {
            case 0:
                sl3Var.T4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                sl3Var.Z4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                sl3Var.X4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
