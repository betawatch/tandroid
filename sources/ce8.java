// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ce8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ he8 b;

    public /* synthetic */ ce8(he8 he8Var, byte b) {
        this.a = b;
        this.b = he8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final he8 he8Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                he8Var.f.f(new Runnable() { // from class: be8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        he8 he8Var2 = he8Var;
                        switch (b3) {
                            case 0:
                                he8Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                dw8 dw8Var = he8Var2.a;
                                if (dw8Var != null) {
                                    dw8Var.k2();
                                    break;
                                }
                                break;
                            default:
                                he8Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                dw8 dw8Var2 = he8Var2.a;
                                if (dw8Var2 != null) {
                                    dw8Var2.k2();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                he8Var.f.f(new Runnable() { // from class: be8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        he8 he8Var2 = he8Var;
                        switch (b32) {
                            case 0:
                                he8Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                dw8 dw8Var = he8Var2.a;
                                if (dw8Var != null) {
                                    dw8Var.k2();
                                    break;
                                }
                                break;
                            default:
                                he8Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                dw8 dw8Var2 = he8Var2.a;
                                if (dw8Var2 != null) {
                                    dw8Var2.k2();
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
