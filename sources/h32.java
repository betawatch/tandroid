// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class h32 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ r32 c;

    public /* synthetic */ h32(r32 r32Var, boolean z, byte b) {
        this.a = b;
        this.c = r32Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int M;
        byte b = this.a;
        boolean z = this.b;
        r32 r32Var = this.c;
        switch (b) {
            case 0:
                s42 s42Var = r32Var.e;
                if (z) {
                    s42Var.E2.setVisibility(8);
                    M = an.M(36.0f);
                } else {
                    s42Var.L2.setVisibility(8);
                    M = 0;
                }
                for (int i = 0; i < s42Var.J1.size(); i++) {
                    ((m52) s42Var.J1.valueAt(i)).setMeasureOffsetY(M);
                }
                if (r32Var.a == animator) {
                    r32Var.a = null;
                    break;
                }
                break;
            default:
                s42 s42Var2 = r32Var.e;
                s42Var2.I2 = z;
                if (!z) {
                    s42Var2.J2.setVisibility(8);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                s42 s42Var = this.c.e;
                if (this.b) {
                    s42Var.L2.setAlpha(0.0f);
                    s42Var.L2.setVisibility(0);
                    int M = an.M(36.0f);
                    for (int i = 0; i < s42Var.J1.size(); i++) {
                        ((m52) s42Var.J1.valueAt(i)).setMeasureOffsetY(M);
                    }
                    break;
                } else {
                    s42Var.E2.setAlpha(0.0f);
                    s42Var.E2.setVisibility(0);
                    break;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
