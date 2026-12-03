// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g28 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l28 b;

    public /* synthetic */ g28(l28 l28Var, byte b) {
        this.a = b;
        this.b = l28Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final l28 l28Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                l28Var.f.f(new Runnable() { // from class: f28
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        l28 l28Var2 = l28Var;
                        switch (b3) {
                            case 0:
                                l28Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                xt8 xt8Var = l28Var2.a;
                                if (xt8Var != null) {
                                    xt8Var.Z();
                                    break;
                                }
                                break;
                            default:
                                l28Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                xt8 xt8Var2 = l28Var2.a;
                                if (xt8Var2 != null) {
                                    xt8Var2.Z();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                l28Var.f.f(new Runnable() { // from class: f28
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        l28 l28Var2 = l28Var;
                        switch (b32) {
                            case 0:
                                l28Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                xt8 xt8Var = l28Var2.a;
                                if (xt8Var != null) {
                                    xt8Var.Z();
                                    break;
                                }
                                break;
                            default:
                                l28Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                xt8 xt8Var2 = l28Var2.a;
                                if (xt8Var2 != null) {
                                    xt8Var2.Z();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}
