// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hw4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zm0 b;

    public /* synthetic */ hw4(zm0 zm0Var, byte b) {
        this.a = b;
        this.b = zm0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zm0 zm0Var = this.b;
        switch (b) {
            case 0:
                ((rw4) zm0Var.c).invalidate();
                break;
            default:
                ((rw4) zm0Var.c).invalidate();
                break;
        }
    }
}
