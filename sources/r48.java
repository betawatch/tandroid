// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class r48 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x48 b;

    public /* synthetic */ r48(x48 x48Var, byte b) {
        this.a = b;
        this.b = x48Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final x48 x48Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                x48Var.f.f(new Runnable() { // from class: q48
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        x48 x48Var2 = x48Var;
                        switch (b3) {
                            case 0:
                                x48Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                q79 q79Var = x48Var2.a;
                                if (q79Var != null) {
                                    q79Var.V();
                                    break;
                                }
                                break;
                            default:
                                x48Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                q79 q79Var2 = x48Var2.a;
                                if (q79Var2 != null) {
                                    q79Var2.V();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                x48Var.f.f(new Runnable() { // from class: q48
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        x48 x48Var2 = x48Var;
                        switch (b32) {
                            case 0:
                                x48Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                q79 q79Var = x48Var2.a;
                                if (q79Var != null) {
                                    q79Var.V();
                                    break;
                                }
                                break;
                            default:
                                x48Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                q79 q79Var2 = x48Var2.a;
                                if (q79Var2 != null) {
                                    q79Var2.V();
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
