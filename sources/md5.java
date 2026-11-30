// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class md5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mc5 b;
    public final /* synthetic */ od5 c;

    public /* synthetic */ md5(od5 od5Var, mc5 mc5Var, byte b) {
        this.a = b;
        this.c = od5Var;
        this.b = mc5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        od5 od5Var = this.c;
        mc5 mc5Var = this.b;
        switch (b) {
            case 0:
                od5Var.O0 = null;
                mc5Var.F = false;
                mc5 mc5Var2 = od5Var.F;
                if (mc5Var2 != null) {
                    if (mc5Var2.getParent() != null) {
                        od5Var.removeView(od5Var.F);
                        od5Var.F.e();
                    }
                    od5Var.F = null;
                    break;
                }
                break;
            case 1:
                od5Var.y.e();
                od5Var.r = null;
                mc5Var.r = false;
                if (!od5Var.b) {
                    od5Var.d();
                    od5Var.E = null;
                    od5Var.d = 0L;
                }
                od5Var.c = od5Var.b ? 1.0f : 0.0f;
                od5Var.j();
                od5Var.g(false);
                if (!od5Var.b) {
                    od5Var.l0.setVisibility(8);
                    od5Var.m0.setVisibility(8);
                    od5Var.f0.setVisibility(8);
                    od5Var.g0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (mc5Var.getParent() != null) {
                    od5Var.removeView(mc5Var);
                    mc5Var.e();
                    break;
                }
                break;
            default:
                if (mc5Var.getParent() != null) {
                    od5Var.removeView(mc5Var);
                    mc5Var.e();
                    break;
                }
                break;
        }
    }
}
