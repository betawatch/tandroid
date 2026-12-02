// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cq4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eq4 b;

    public /* synthetic */ cq4(eq4 eq4Var, byte b) {
        this.a = b;
        this.b = eq4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        eq4 eq4Var = this.b;
        switch (b) {
            case 0:
                eq4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eq4Var.invalidate();
                break;
            case 1:
                eq4Var.getClass();
                eq4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                eq4Var.invalidate();
                break;
            default:
                eq4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eq4Var.invalidate();
                break;
        }
    }
}
