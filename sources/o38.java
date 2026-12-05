// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o38 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u38 b;

    public /* synthetic */ o38(u38 u38Var, byte b) {
        this.a = b;
        this.b = u38Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final u38 u38Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                u38Var.f.f(new Runnable() { // from class: n38
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        u38 u38Var2 = u38Var;
                        switch (b3) {
                            case 0:
                                u38Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                vp8 vp8Var = u38Var2.a;
                                if (vp8Var != null) {
                                    vp8Var.c0();
                                    break;
                                }
                                break;
                            default:
                                u38Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                vp8 vp8Var2 = u38Var2.a;
                                if (vp8Var2 != null) {
                                    vp8Var2.c0();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                u38Var.f.f(new Runnable() { // from class: n38
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        u38 u38Var2 = u38Var;
                        switch (b32) {
                            case 0:
                                u38Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                vp8 vp8Var = u38Var2.a;
                                if (vp8Var != null) {
                                    vp8Var.c0();
                                    break;
                                }
                                break;
                            default:
                                u38Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                vp8 vp8Var2 = u38Var2.a;
                                if (vp8Var2 != null) {
                                    vp8Var2.c0();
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
