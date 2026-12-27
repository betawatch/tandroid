// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j92 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n92 b;

    public /* synthetic */ j92(n92 n92Var, byte b) {
        this.a = b;
        this.b = n92Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        n92 n92Var = this.b;
        switch (b) {
            case 0:
                n92Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n92Var.invalidate();
                break;
            default:
                n92Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n92Var.invalidate();
                break;
        }
    }
}
