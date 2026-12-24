// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q78 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v78 b;

    public /* synthetic */ q78(v78 v78Var, byte b) {
        this.a = b;
        this.b = v78Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final v78 v78Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                v78Var.f.f(new Runnable() { // from class: p78
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        v78 v78Var2 = v78Var;
                        switch (b3) {
                            case 0:
                                v78Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                hm8 hm8Var = v78Var2.a;
                                if (hm8Var != null) {
                                    hm8Var.A2();
                                    break;
                                }
                                break;
                            default:
                                v78Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                hm8 hm8Var2 = v78Var2.a;
                                if (hm8Var2 != null) {
                                    hm8Var2.A2();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                v78Var.f.f(new Runnable() { // from class: p78
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        v78 v78Var2 = v78Var;
                        switch (b32) {
                            case 0:
                                v78Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                hm8 hm8Var = v78Var2.a;
                                if (hm8Var != null) {
                                    hm8Var.A2();
                                    break;
                                }
                                break;
                            default:
                                v78Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                hm8 hm8Var2 = v78Var2.a;
                                if (hm8Var2 != null) {
                                    hm8Var2.A2();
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
