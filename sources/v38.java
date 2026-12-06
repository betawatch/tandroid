// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class v38 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a48 b;

    public /* synthetic */ v38(a48 a48Var, byte b) {
        this.a = b;
        this.b = a48Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final a48 a48Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                a48Var.f.f(new Runnable() { // from class: u38
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        a48 a48Var2 = a48Var;
                        switch (b3) {
                            case 0:
                                a48Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                cp8 cp8Var = a48Var2.a;
                                if (cp8Var != null) {
                                    cp8Var.Y();
                                    break;
                                }
                                break;
                            default:
                                a48Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                cp8 cp8Var2 = a48Var2.a;
                                if (cp8Var2 != null) {
                                    cp8Var2.Y();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                a48Var.f.f(new Runnable() { // from class: u38
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        a48 a48Var2 = a48Var;
                        switch (b32) {
                            case 0:
                                a48Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                cp8 cp8Var = a48Var2.a;
                                if (cp8Var != null) {
                                    cp8Var.Y();
                                    break;
                                }
                                break;
                            default:
                                a48Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                cp8 cp8Var2 = a48Var2.a;
                                if (cp8Var2 != null) {
                                    cp8Var2.Y();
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
