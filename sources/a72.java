// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a72 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e72 b;

    public /* synthetic */ a72(e72 e72Var, byte b) {
        this.a = b;
        this.b = e72Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        e72 e72Var = this.b;
        switch (b) {
            case 0:
                e72Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e72Var.invalidate();
                break;
            default:
                e72Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e72Var.invalidate();
                break;
        }
    }
}
