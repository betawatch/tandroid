// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fz7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kz7 b;

    public /* synthetic */ fz7(kz7 kz7Var, byte b) {
        this.a = b;
        this.b = kz7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final kz7 kz7Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                kz7Var.f.f(new Runnable() { // from class: ez7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        kz7 kz7Var2 = kz7Var;
                        switch (b3) {
                            case 0:
                                kz7Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                ui4 ui4Var = kz7Var2.a;
                                if (ui4Var != null) {
                                    ui4Var.v();
                                    break;
                                }
                                break;
                            default:
                                kz7Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                ui4 ui4Var2 = kz7Var2.a;
                                if (ui4Var2 != null) {
                                    ui4Var2.v();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                kz7Var.f.f(new Runnable() { // from class: ez7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        kz7 kz7Var2 = kz7Var;
                        switch (b32) {
                            case 0:
                                kz7Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                ui4 ui4Var = kz7Var2.a;
                                if (ui4Var != null) {
                                    ui4Var.v();
                                    break;
                                }
                                break;
                            default:
                                kz7Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                ui4 ui4Var2 = kz7Var2.a;
                                if (ui4Var2 != null) {
                                    ui4Var2.v();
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
