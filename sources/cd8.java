// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class cd8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hd8 b;

    public /* synthetic */ cd8(hd8 hd8Var, byte b) {
        this.a = b;
        this.b = hd8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final hd8 hd8Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                hd8Var.f.f(new Runnable() { // from class: bd8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        hd8 hd8Var2 = hd8Var;
                        switch (b3) {
                            case 0:
                                hd8Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                dv8 dv8Var = hd8Var2.a;
                                if (dv8Var != null) {
                                    dv8Var.k2();
                                    break;
                                }
                                break;
                            default:
                                hd8Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                dv8 dv8Var2 = hd8Var2.a;
                                if (dv8Var2 != null) {
                                    dv8Var2.k2();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                hd8Var.f.f(new Runnable() { // from class: bd8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        hd8 hd8Var2 = hd8Var;
                        switch (b32) {
                            case 0:
                                hd8Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                dv8 dv8Var = hd8Var2.a;
                                if (dv8Var != null) {
                                    dv8Var.k2();
                                    break;
                                }
                                break;
                            default:
                                hd8Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                dv8 dv8Var2 = hd8Var2.a;
                                if (dv8Var2 != null) {
                                    dv8Var2.k2();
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
