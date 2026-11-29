// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mo4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oo4 b;

    public /* synthetic */ mo4(oo4 oo4Var, byte b) {
        this.a = b;
        this.b = oo4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        oo4 oo4Var = this.b;
        switch (b) {
            case 0:
                oo4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oo4Var.invalidate();
                break;
            case 1:
                oo4Var.getClass();
                oo4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                oo4Var.invalidate();
                break;
            default:
                oo4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oo4Var.invalidate();
                break;
        }
    }
}
