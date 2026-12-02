// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
