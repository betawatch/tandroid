// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hr4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jr4 b;

    public /* synthetic */ hr4(jr4 jr4Var, byte b) {
        this.a = b;
        this.b = jr4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jr4 jr4Var = this.b;
        switch (b) {
            case 0:
                jr4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jr4Var.invalidate();
                break;
            case 1:
                jr4Var.getClass();
                jr4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                jr4Var.invalidate();
                break;
            default:
                jr4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jr4Var.invalidate();
                break;
        }
    }
}
