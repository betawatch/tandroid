// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class tf5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ te5 b;
    public final /* synthetic */ vf5 c;

    public /* synthetic */ tf5(vf5 vf5Var, te5 te5Var, byte b) {
        this.a = b;
        this.c = vf5Var;
        this.b = te5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vf5 vf5Var = this.c;
        te5 te5Var = this.b;
        switch (b) {
            case 0:
                vf5Var.O0 = null;
                te5Var.F = false;
                te5 te5Var2 = vf5Var.F;
                if (te5Var2 != null) {
                    if (te5Var2.getParent() != null) {
                        vf5Var.removeView(vf5Var.F);
                        vf5Var.F.e();
                    }
                    vf5Var.F = null;
                    break;
                }
                break;
            case 1:
                vf5Var.y.e();
                vf5Var.r = null;
                te5Var.r = false;
                if (!vf5Var.b) {
                    vf5Var.d();
                    vf5Var.E = null;
                    vf5Var.d = 0L;
                }
                vf5Var.c = vf5Var.b ? 1.0f : 0.0f;
                vf5Var.j();
                vf5Var.g(false);
                if (!vf5Var.b) {
                    vf5Var.l0.setVisibility(8);
                    vf5Var.m0.setVisibility(8);
                    vf5Var.f0.setVisibility(8);
                    vf5Var.g0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (te5Var.getParent() != null) {
                    vf5Var.removeView(te5Var);
                    te5Var.e();
                    break;
                }
                break;
            default:
                if (te5Var.getParent() != null) {
                    vf5Var.removeView(te5Var);
                    te5Var.e();
                    break;
                }
                break;
        }
    }
}
