// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fa6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ia6 b;
    public final /* synthetic */ ha6 c;

    public /* synthetic */ fa6(ia6 ia6Var, ha6 ha6Var, byte b) {
        this.a = b;
        this.b = ia6Var;
        this.c = ha6Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ha6 ha6Var = this.c;
        ia6 ia6Var = this.b;
        switch (b) {
            case 0:
                ha6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ia6Var.invalidate();
                break;
            default:
                ia6Var.getClass();
                ha6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ia6Var.invalidate();
                break;
        }
    }
}
