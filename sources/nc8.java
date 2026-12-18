// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nc8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sc8 b;

    public /* synthetic */ nc8(sc8 sc8Var, byte b) {
        this.a = b;
        this.b = sc8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final sc8 sc8Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                sc8Var.f.f(new Runnable() { // from class: mc8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        sc8 sc8Var2 = sc8Var;
                        switch (b3) {
                            case 0:
                                sc8Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                it8 it8Var = sc8Var2.a;
                                if (it8Var != null) {
                                    it8Var.B1();
                                    break;
                                }
                                break;
                            default:
                                sc8Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                it8 it8Var2 = sc8Var2.a;
                                if (it8Var2 != null) {
                                    it8Var2.B1();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                sc8Var.f.f(new Runnable() { // from class: mc8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        sc8 sc8Var2 = sc8Var;
                        switch (b32) {
                            case 0:
                                sc8Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                it8 it8Var = sc8Var2.a;
                                if (it8Var != null) {
                                    it8Var.B1();
                                    break;
                                }
                                break;
                            default:
                                sc8Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                it8 it8Var2 = sc8Var2.a;
                                if (it8Var2 != null) {
                                    it8Var2.B1();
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
