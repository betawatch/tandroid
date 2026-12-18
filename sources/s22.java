// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class s22 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ c32 c;

    public /* synthetic */ s22(c32 c32Var, boolean z, byte b) {
        this.a = b;
        this.c = c32Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int M;
        byte b = this.a;
        boolean z = this.b;
        c32 c32Var = this.c;
        switch (b) {
            case 0:
                d42 d42Var = c32Var.e;
                if (z) {
                    d42Var.E2.setVisibility(8);
                    M = cm.M(36.0f);
                } else {
                    d42Var.L2.setVisibility(8);
                    M = 0;
                }
                for (int i = 0; i < d42Var.J1.size(); i++) {
                    ((x42) d42Var.J1.valueAt(i)).setMeasureOffsetY(M);
                }
                if (c32Var.a == animator) {
                    c32Var.a = null;
                    break;
                }
                break;
            default:
                d42 d42Var2 = c32Var.e;
                d42Var2.I2 = z;
                if (!z) {
                    d42Var2.J2.setVisibility(8);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                d42 d42Var = this.c.e;
                if (this.b) {
                    d42Var.L2.setAlpha(0.0f);
                    d42Var.L2.setVisibility(0);
                    int M = cm.M(36.0f);
                    for (int i = 0; i < d42Var.J1.size(); i++) {
                        ((x42) d42Var.J1.valueAt(i)).setMeasureOffsetY(M);
                    }
                    break;
                } else {
                    d42Var.E2.setAlpha(0.0f);
                    d42Var.E2.setVisibility(0);
                    break;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
