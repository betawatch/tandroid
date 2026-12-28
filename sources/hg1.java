// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hg1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ig1 b;

    public /* synthetic */ hg1(ig1 ig1Var, byte b) {
        this.a = b;
        this.b = ig1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ig1 ig1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ig1Var.n = floatValue;
                ig1Var.f.setTranslationX(floatValue * nm.M(16.0f));
                ig1Var.d.setAlpha(ig1Var.n);
                break;
            default:
                ig1Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = aje.t6;
                wie wieVar = ig1Var.b;
                int f = ro2.f(ig1Var.J, aje.u0(i, wieVar), aje.u0(aje.h6, wieVar));
                ig1Var.e.b(f);
                ig1Var.f.setTextColor(f);
                break;
        }
    }
}
