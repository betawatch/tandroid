// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q18 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v18 b;

    public /* synthetic */ q18(v18 v18Var, byte b) {
        this.a = b;
        this.b = v18Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final v18 v18Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                v18Var.f.f(new Runnable() { // from class: p18
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        v18 v18Var2 = v18Var;
                        switch (b3) {
                            case 0:
                                v18Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                ic9 ic9Var = v18Var2.a;
                                if (ic9Var != null) {
                                    ic9Var.f0();
                                    break;
                                }
                                break;
                            default:
                                v18Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                ic9 ic9Var2 = v18Var2.a;
                                if (ic9Var2 != null) {
                                    ic9Var2.f0();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                v18Var.f.f(new Runnable() { // from class: p18
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        v18 v18Var2 = v18Var;
                        switch (b32) {
                            case 0:
                                v18Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                ic9 ic9Var = v18Var2.a;
                                if (ic9Var != null) {
                                    ic9Var.f0();
                                    break;
                                }
                                break;
                            default:
                                v18Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                ic9 ic9Var2 = v18Var2.a;
                                if (ic9Var2 != null) {
                                    ic9Var2.f0();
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
