// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l76 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o76 b;
    public final /* synthetic */ n76 c;

    public /* synthetic */ l76(o76 o76Var, n76 n76Var, byte b) {
        this.a = b;
        this.b = o76Var;
        this.c = n76Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        n76 n76Var = this.c;
        o76 o76Var = this.b;
        switch (b) {
            case 0:
                n76Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o76Var.invalidate();
                break;
            default:
                o76Var.getClass();
                n76Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o76Var.invalidate();
                break;
        }
    }
}
