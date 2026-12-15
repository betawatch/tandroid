// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class uh5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg5 b;
    public final /* synthetic */ wh5 c;

    public /* synthetic */ uh5(wh5 wh5Var, vg5 vg5Var, byte b) {
        this.a = b;
        this.c = wh5Var;
        this.b = vg5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wh5 wh5Var = this.c;
        vg5 vg5Var = this.b;
        switch (b) {
            case 0:
                wh5Var.O0 = null;
                vg5Var.F = false;
                vg5 vg5Var2 = wh5Var.F;
                if (vg5Var2 != null) {
                    if (vg5Var2.getParent() != null) {
                        wh5Var.removeView(wh5Var.F);
                        wh5Var.F.e();
                    }
                    wh5Var.F = null;
                    break;
                }
                break;
            case 1:
                wh5Var.y.e();
                wh5Var.r = null;
                vg5Var.r = false;
                if (!wh5Var.b) {
                    wh5Var.d();
                    wh5Var.E = null;
                    wh5Var.d = 0L;
                }
                wh5Var.c = wh5Var.b ? 1.0f : 0.0f;
                wh5Var.j();
                wh5Var.g(false);
                if (!wh5Var.b) {
                    wh5Var.l0.setVisibility(8);
                    wh5Var.m0.setVisibility(8);
                    wh5Var.f0.setVisibility(8);
                    wh5Var.g0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (vg5Var.getParent() != null) {
                    wh5Var.removeView(vg5Var);
                    vg5Var.e();
                    break;
                }
                break;
            default:
                if (vg5Var.getParent() != null) {
                    wh5Var.removeView(vg5Var);
                    vg5Var.e();
                    break;
                }
                break;
        }
    }
}
