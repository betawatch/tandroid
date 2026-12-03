// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ej3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl3 b;
    public final /* synthetic */ float c;

    public /* synthetic */ ej3(rl3 rl3Var, float f, byte b) {
        this.a = b;
        this.b = rl3Var;
        this.c = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.c;
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                rl3Var.f4(f, valueAnimator);
                break;
            default:
                rl3Var.T3(f, valueAnimator);
                break;
        }
    }
}
