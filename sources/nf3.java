// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nf3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xf3 b;

    public /* synthetic */ nf3(xf3 xf3Var, byte b) {
        this.a = b;
        this.b = xf3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xf3 xf3Var = this.b;
        switch (b) {
            case 0:
                xf3Var.W3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xf3Var.invalidate();
                break;
            case 1:
                xf3Var.X3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xf3Var.invalidate();
                break;
            default:
                xf3Var.z4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xf3Var.invalidate();
                break;
        }
    }
}
