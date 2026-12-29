// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class o12 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ c90 c;

    public /* synthetic */ o12(c90 c90Var, boolean z, byte b) {
        this.a = b;
        this.c = c90Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int M;
        byte b = this.a;
        boolean z = this.b;
        c90 c90Var = this.c;
        switch (b) {
            case 0:
                w22 w22Var = (w22) c90Var.e;
                if (z) {
                    w22Var.E2.setVisibility(8);
                    M = nm.M(36.0f);
                } else {
                    w22Var.L2.setVisibility(8);
                    M = 0;
                }
                for (int i = 0; i < w22Var.J1.size(); i++) {
                    ((q32) w22Var.J1.valueAt(i)).setMeasureOffsetY(M);
                }
                if (((ValueAnimator) c90Var.b) == animator) {
                    c90Var.b = null;
                    break;
                }
                break;
            default:
                w22 w22Var2 = (w22) c90Var.e;
                w22Var2.I2 = z;
                if (!z) {
                    w22Var2.J2.setVisibility(8);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                w22 w22Var = (w22) this.c.e;
                if (this.b) {
                    w22Var.L2.setAlpha(0.0f);
                    w22Var.L2.setVisibility(0);
                    int M = nm.M(36.0f);
                    for (int i = 0; i < w22Var.J1.size(); i++) {
                        ((q32) w22Var.J1.valueAt(i)).setMeasureOffsetY(M);
                    }
                    break;
                } else {
                    w22Var.E2.setAlpha(0.0f);
                    w22Var.E2.setVisibility(0);
                    break;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
