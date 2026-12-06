// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class uf5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vf5 b;

    public /* synthetic */ uf5(vf5 vf5Var, byte b) {
        this.a = b;
        this.b = vf5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vf5 vf5Var = this.b;
        switch (b) {
            case 0:
                vf5Var.O0 = null;
                vf5Var.E.F = false;
                te5 te5Var = vf5Var.F;
                if (te5Var != null) {
                    if (te5Var.getParent() != null) {
                        vf5Var.removeView(vf5Var.F);
                        vf5Var.F.e();
                    }
                    vf5Var.F = null;
                    break;
                }
                break;
            case 1:
                super.onAnimationEnd(animator);
                vf5Var.K0 = null;
                vf5Var.J0 = 0.0f;
                vf5Var.invalidate();
                break;
            default:
                vf5Var.C0 = null;
                vf5Var.z0 = 1.0f;
                vf5Var.s0 = 0.0f;
                vf5Var.t0 = 0.0f;
                vf5Var.invalidate();
                break;
        }
    }
}
