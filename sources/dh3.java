// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dh3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nh3 b;

    public /* synthetic */ dh3(nh3 nh3Var, byte b) {
        this.a = b;
        this.b = nh3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nh3 nh3Var = this.b;
        switch (b) {
            case 0:
                nh3Var.W3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nh3Var.invalidate();
                break;
            case 1:
                nh3Var.X3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nh3Var.invalidate();
                break;
            default:
                nh3Var.z4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nh3Var.invalidate();
                break;
        }
    }
}
