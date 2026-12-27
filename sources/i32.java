// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class i32 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ s32 c;

    public /* synthetic */ i32(s32 s32Var, boolean z, byte b) {
        this.a = b;
        this.c = s32Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int M;
        byte b = this.a;
        boolean z = this.b;
        s32 s32Var = this.c;
        switch (b) {
            case 0:
                t42 t42Var = s32Var.e;
                if (z) {
                    t42Var.E2.setVisibility(8);
                    M = an.M(36.0f);
                } else {
                    t42Var.L2.setVisibility(8);
                    M = 0;
                }
                for (int i = 0; i < t42Var.J1.size(); i++) {
                    ((n52) t42Var.J1.valueAt(i)).setMeasureOffsetY(M);
                }
                if (s32Var.a == animator) {
                    s32Var.a = null;
                    break;
                }
                break;
            default:
                t42 t42Var2 = s32Var.e;
                t42Var2.I2 = z;
                if (!z) {
                    t42Var2.J2.setVisibility(8);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                t42 t42Var = this.c.e;
                if (this.b) {
                    t42Var.L2.setAlpha(0.0f);
                    t42Var.L2.setVisibility(0);
                    int M = an.M(36.0f);
                    for (int i = 0; i < t42Var.J1.size(); i++) {
                        ((n52) t42Var.J1.valueAt(i)).setMeasureOffsetY(M);
                    }
                    break;
                } else {
                    t42Var.E2.setAlpha(0.0f);
                    t42Var.E2.setVisibility(0);
                    break;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
