// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gr4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ir4 b;

    public /* synthetic */ gr4(ir4 ir4Var, byte b) {
        this.a = b;
        this.b = ir4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ir4 ir4Var = this.b;
        switch (b) {
            case 0:
                ir4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ir4Var.invalidate();
                break;
            case 1:
                ir4Var.getClass();
                ir4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                ir4Var.invalidate();
                break;
            default:
                ir4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ir4Var.invalidate();
                break;
        }
    }
}
