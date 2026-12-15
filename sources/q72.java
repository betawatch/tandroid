// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q72 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u72 b;

    public /* synthetic */ q72(u72 u72Var, byte b) {
        this.a = b;
        this.b = u72Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u72 u72Var = this.b;
        switch (b) {
            case 0:
                u72Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u72Var.invalidate();
                break;
            default:
                u72Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u72Var.invalidate();
                break;
        }
    }
}
