// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hv1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tk7 b;

    public /* synthetic */ hv1(tk7 tk7Var, byte b) {
        this.a = b;
        this.b = tk7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tk7 tk7Var = this.b;
        switch (b) {
            case 0:
                tk7Var.q(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                tk7Var.q(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                tk7Var.q(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
