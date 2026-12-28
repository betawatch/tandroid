// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d68 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i68 b;

    public /* synthetic */ d68(i68 i68Var, byte b) {
        this.a = b;
        this.b = i68Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final i68 i68Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                i68Var.f.f(new Runnable() { // from class: c68
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        i68 i68Var2 = i68Var;
                        switch (b3) {
                            case 0:
                                i68Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                p77 p77Var = i68Var2.a;
                                if (p77Var != null) {
                                    p77Var.e0();
                                    break;
                                }
                                break;
                            default:
                                i68Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                p77 p77Var2 = i68Var2.a;
                                if (p77Var2 != null) {
                                    p77Var2.e0();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                i68Var.f.f(new Runnable() { // from class: c68
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        i68 i68Var2 = i68Var;
                        switch (b32) {
                            case 0:
                                i68Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                p77 p77Var = i68Var2.a;
                                if (p77Var != null) {
                                    p77Var.e0();
                                    break;
                                }
                                break;
                            default:
                                i68Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                p77 p77Var2 = i68Var2.a;
                                if (p77Var2 != null) {
                                    p77Var2.e0();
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
