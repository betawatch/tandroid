// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class v08 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a18 b;

    public /* synthetic */ v08(a18 a18Var, byte b) {
        this.a = b;
        this.b = a18Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final a18 a18Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                a18Var.f.f(new Runnable() { // from class: u08
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        a18 a18Var2 = a18Var;
                        switch (b3) {
                            case 0:
                                a18Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                i88 i88Var = a18Var2.a;
                                if (i88Var != null) {
                                    i88Var.O();
                                    break;
                                }
                                break;
                            default:
                                a18Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                i88 i88Var2 = a18Var2.a;
                                if (i88Var2 != null) {
                                    i88Var2.O();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                a18Var.f.f(new Runnable() { // from class: u08
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        a18 a18Var2 = a18Var;
                        switch (b32) {
                            case 0:
                                a18Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                i88 i88Var = a18Var2.a;
                                if (i88Var != null) {
                                    i88Var.O();
                                    break;
                                }
                                break;
                            default:
                                a18Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                i88 i88Var2 = a18Var2.a;
                                if (i88Var2 != null) {
                                    i88Var2.O();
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
