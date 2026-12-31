// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class k02 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ x80 c;

    public /* synthetic */ k02(x80 x80Var, boolean z, byte b) {
        this.a = b;
        this.c = x80Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int M;
        byte b = this.a;
        boolean z = this.b;
        x80 x80Var = this.c;
        switch (b) {
            case 0:
                s12 s12Var = (s12) x80Var.e;
                if (z) {
                    s12Var.E2.setVisibility(8);
                    M = pm.M(36.0f);
                } else {
                    s12Var.L2.setVisibility(8);
                    M = 0;
                }
                for (int i = 0; i < s12Var.J1.size(); i++) {
                    ((m22) s12Var.J1.valueAt(i)).setMeasureOffsetY(M);
                }
                if (((ValueAnimator) x80Var.b) == animator) {
                    x80Var.b = null;
                    break;
                }
                break;
            default:
                s12 s12Var2 = (s12) x80Var.e;
                s12Var2.I2 = z;
                if (!z) {
                    s12Var2.J2.setVisibility(8);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                s12 s12Var = (s12) this.c.e;
                if (this.b) {
                    s12Var.L2.setAlpha(0.0f);
                    s12Var.L2.setVisibility(0);
                    int M = pm.M(36.0f);
                    for (int i = 0; i < s12Var.J1.size(); i++) {
                        ((m22) s12Var.J1.valueAt(i)).setMeasureOffsetY(M);
                    }
                    break;
                } else {
                    s12Var.E2.setAlpha(0.0f);
                    s12Var.E2.setVisibility(0);
                    break;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
