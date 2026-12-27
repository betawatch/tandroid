// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ly0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nz0 b;

    public /* synthetic */ ly0(nz0 nz0Var, byte b) {
        this.a = b;
        this.b = nz0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nz0 nz0Var = this.b;
        switch (b) {
            case 0:
                nz0Var.V0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nz0Var.h();
                break;
            default:
                nz0Var.I.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
