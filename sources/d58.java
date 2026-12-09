// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d58 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i58 b;

    public /* synthetic */ d58(i58 i58Var, byte b) {
        this.a = b;
        this.b = i58Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final i58 i58Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                i58Var.f.f(new Runnable() { // from class: c58
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        i58 i58Var2 = i58Var;
                        switch (b3) {
                            case 0:
                                i58Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                tm4 tm4Var = i58Var2.a;
                                if (tm4Var != null) {
                                    tm4Var.O();
                                    break;
                                }
                                break;
                            default:
                                i58Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                tm4 tm4Var2 = i58Var2.a;
                                if (tm4Var2 != null) {
                                    tm4Var2.O();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                i58Var.f.f(new Runnable() { // from class: c58
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        i58 i58Var2 = i58Var;
                        switch (b32) {
                            case 0:
                                i58Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                tm4 tm4Var = i58Var2.a;
                                if (tm4Var != null) {
                                    tm4Var.O();
                                    break;
                                }
                                break;
                            default:
                                i58Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                tm4 tm4Var2 = i58Var2.a;
                                if (tm4Var2 != null) {
                                    tm4Var2.O();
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
