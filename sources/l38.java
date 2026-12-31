// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class l38 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q38 b;

    public /* synthetic */ l38(q38 q38Var, byte b) {
        this.a = b;
        this.b = q38Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final q38 q38Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                q38Var.f.f(new Runnable() { // from class: k38
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        q38 q38Var2 = q38Var;
                        switch (b3) {
                            case 0:
                                q38Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                g88 g88Var = q38Var2.a;
                                if (g88Var != null) {
                                    g88Var.x0();
                                    break;
                                }
                                break;
                            default:
                                q38Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                g88 g88Var2 = q38Var2.a;
                                if (g88Var2 != null) {
                                    g88Var2.x0();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                q38Var.f.f(new Runnable() { // from class: k38
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        q38 q38Var2 = q38Var;
                        switch (b32) {
                            case 0:
                                q38Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                g88 g88Var = q38Var2.a;
                                if (g88Var != null) {
                                    g88Var.x0();
                                    break;
                                }
                                break;
                            default:
                                q38Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                g88 g88Var2 = q38Var2.a;
                                if (g88Var2 != null) {
                                    g88Var2.x0();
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
