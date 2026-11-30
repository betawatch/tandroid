// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m08 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r08 b;

    public /* synthetic */ m08(r08 r08Var, byte b) {
        this.a = b;
        this.b = r08Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final r08 r08Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                r08Var.f.f(new Runnable() { // from class: l08
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        r08 r08Var2 = r08Var;
                        switch (b3) {
                            case 0:
                                r08Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                es8 es8Var = r08Var2.a;
                                if (es8Var != null) {
                                    es8Var.a0();
                                    break;
                                }
                                break;
                            default:
                                r08Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                es8 es8Var2 = r08Var2.a;
                                if (es8Var2 != null) {
                                    es8Var2.a0();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                r08Var.f.f(new Runnable() { // from class: l08
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        r08 r08Var2 = r08Var;
                        switch (b32) {
                            case 0:
                                r08Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                es8 es8Var = r08Var2.a;
                                if (es8Var != null) {
                                    es8Var.a0();
                                    break;
                                }
                                break;
                            default:
                                r08Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                es8 es8Var2 = r08Var2.a;
                                if (es8Var2 != null) {
                                    es8Var2.a0();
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
