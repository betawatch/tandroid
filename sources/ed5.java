// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ed5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ec5 b;
    public final /* synthetic */ gd5 c;

    public /* synthetic */ ed5(gd5 gd5Var, ec5 ec5Var, byte b) {
        this.a = b;
        this.c = gd5Var;
        this.b = ec5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gd5 gd5Var = this.c;
        ec5 ec5Var = this.b;
        switch (b) {
            case 0:
                gd5Var.O0 = null;
                ec5Var.F = false;
                ec5 ec5Var2 = gd5Var.F;
                if (ec5Var2 != null) {
                    if (ec5Var2.getParent() != null) {
                        gd5Var.removeView(gd5Var.F);
                        gd5Var.F.e();
                    }
                    gd5Var.F = null;
                    break;
                }
                break;
            case 1:
                gd5Var.y.e();
                gd5Var.r = null;
                ec5Var.r = false;
                if (!gd5Var.b) {
                    gd5Var.d();
                    gd5Var.E = null;
                    gd5Var.d = 0L;
                }
                gd5Var.c = gd5Var.b ? 1.0f : 0.0f;
                gd5Var.j();
                gd5Var.g(false);
                if (!gd5Var.b) {
                    gd5Var.l0.setVisibility(8);
                    gd5Var.m0.setVisibility(8);
                    gd5Var.f0.setVisibility(8);
                    gd5Var.g0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (ec5Var.getParent() != null) {
                    gd5Var.removeView(ec5Var);
                    ec5Var.e();
                    break;
                }
                break;
            default:
                if (ec5Var.getParent() != null) {
                    gd5Var.removeView(ec5Var);
                    ec5Var.e();
                    break;
                }
                break;
        }
    }
}
