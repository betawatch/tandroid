// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t58 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y58 b;

    public /* synthetic */ t58(y58 y58Var, byte b) {
        this.a = b;
        this.b = y58Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final y58 y58Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                y58Var.f.f(new Runnable() { // from class: s58
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        y58 y58Var2 = y58Var;
                        switch (b3) {
                            case 0:
                                y58Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                fv8 fv8Var = y58Var2.a;
                                if (fv8Var != null) {
                                    fv8Var.o2();
                                    break;
                                }
                                break;
                            default:
                                y58Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                fv8 fv8Var2 = y58Var2.a;
                                if (fv8Var2 != null) {
                                    fv8Var2.o2();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                y58Var.f.f(new Runnable() { // from class: s58
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        y58 y58Var2 = y58Var;
                        switch (b32) {
                            case 0:
                                y58Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                fv8 fv8Var = y58Var2.a;
                                if (fv8Var != null) {
                                    fv8Var.o2();
                                    break;
                                }
                                break;
                            default:
                                y58Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                fv8 fv8Var2 = y58Var2.a;
                                if (fv8Var2 != null) {
                                    fv8Var2.o2();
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
