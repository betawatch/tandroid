// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class h28 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m28 b;

    public /* synthetic */ h28(m28 m28Var, byte b) {
        this.a = b;
        this.b = m28Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(final ValueAnimator valueAnimator) {
        byte b = this.a;
        final m28 m28Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                m28Var.f.f(new Runnable() { // from class: g28
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        m28 m28Var2 = m28Var;
                        switch (b3) {
                            case 0:
                                m28Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                yt8 yt8Var = m28Var2.a;
                                if (yt8Var != null) {
                                    yt8Var.Z();
                                    break;
                                }
                                break;
                            default:
                                m28Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                yt8 yt8Var2 = m28Var2.a;
                                if (yt8Var2 != null) {
                                    yt8Var2.Z();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                m28Var.f.f(new Runnable() { // from class: g28
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        ValueAnimator valueAnimator2 = valueAnimator;
                        m28 m28Var2 = m28Var;
                        switch (b32) {
                            case 0:
                                m28Var2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                yt8 yt8Var = m28Var2.a;
                                if (yt8Var != null) {
                                    yt8Var.Z();
                                    break;
                                }
                                break;
                            default:
                                m28Var2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                yt8 yt8Var2 = m28Var2.a;
                                if (yt8Var2 != null) {
                                    yt8Var2.Z();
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
