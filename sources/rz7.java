// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rz7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wz7 b;

    public /* synthetic */ rz7(wz7 wz7Var, byte b) {
        this.a = b;
        this.b = wz7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final wz7 wz7Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                wz7Var.f.f(new Runnable() { // from class: qz7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        wz7 wz7Var2 = wz7Var;
                        switch (b3) {
                            case 0:
                                wz7Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                dr8 dr8Var = wz7Var2.a;
                                if (dr8Var != null) {
                                    dr8Var.a0();
                                    break;
                                }
                                break;
                            default:
                                wz7Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                dr8 dr8Var2 = wz7Var2.a;
                                if (dr8Var2 != null) {
                                    dr8Var2.a0();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                wz7Var.f.f(new Runnable() { // from class: qz7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        wz7 wz7Var2 = wz7Var;
                        switch (b32) {
                            case 0:
                                wz7Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                dr8 dr8Var = wz7Var2.a;
                                if (dr8Var != null) {
                                    dr8Var.a0();
                                    break;
                                }
                                break;
                            default:
                                wz7Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                dr8 dr8Var2 = wz7Var2.a;
                                if (dr8Var2 != null) {
                                    dr8Var2.a0();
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
