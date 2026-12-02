// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r18 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w18 b;

    public /* synthetic */ r18(w18 w18Var, byte b) {
        this.a = b;
        this.b = w18Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final w18 w18Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                w18Var.f.f(new Runnable() { // from class: q18
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        w18 w18Var2 = w18Var;
                        switch (b3) {
                            case 0:
                                w18Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                jc9 jc9Var = w18Var2.a;
                                if (jc9Var != null) {
                                    jc9Var.f0();
                                    break;
                                }
                                break;
                            default:
                                w18Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                jc9 jc9Var2 = w18Var2.a;
                                if (jc9Var2 != null) {
                                    jc9Var2.f0();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                w18Var.f.f(new Runnable() { // from class: q18
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        w18 w18Var2 = w18Var;
                        switch (b32) {
                            case 0:
                                w18Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                jc9 jc9Var = w18Var2.a;
                                if (jc9Var != null) {
                                    jc9Var.f0();
                                    break;
                                }
                                break;
                            default:
                                w18Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                jc9 jc9Var2 = w18Var2.a;
                                if (jc9Var2 != null) {
                                    jc9Var2.f0();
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
