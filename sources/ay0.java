// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ay0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hy0 b;

    public /* synthetic */ ay0(hy0 hy0Var, byte b) {
        this.a = b;
        this.b = hy0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hy0 hy0Var = this.b;
        switch (b) {
            case 0:
                hy0Var.W = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hy0Var.invalidate();
                break;
            case 1:
                hy0Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            default:
                hy0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hy0Var.invalidate();
                break;
        }
    }
}
