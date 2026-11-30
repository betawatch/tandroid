// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class mf0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pf0 b;

    public /* synthetic */ mf0(pf0 pf0Var, byte b) {
        this.a = b;
        this.b = pf0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pf0 pf0Var = this.b;
        switch (b) {
            case 0:
                pf0Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pf0Var.I = true;
                pf0Var.invalidate();
                break;
            case 1:
                pf0Var.l0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pf0Var.I = true;
                pf0Var.invalidate();
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pf0Var.w0 = floatValue;
                pf0Var.u0.setAlpha(floatValue);
                pf0Var.invalidate();
                break;
        }
    }
}
