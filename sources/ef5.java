// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ef5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ee5 b;
    public final /* synthetic */ gf5 c;

    public /* synthetic */ ef5(gf5 gf5Var, ee5 ee5Var, byte b) {
        this.a = b;
        this.c = gf5Var;
        this.b = ee5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gf5 gf5Var = this.c;
        ee5 ee5Var = this.b;
        switch (b) {
            case 0:
                gf5Var.O0 = null;
                ee5Var.F = false;
                ee5 ee5Var2 = gf5Var.F;
                if (ee5Var2 != null) {
                    if (ee5Var2.getParent() != null) {
                        gf5Var.removeView(gf5Var.F);
                        gf5Var.F.e();
                    }
                    gf5Var.F = null;
                    break;
                }
                break;
            case 1:
                gf5Var.y.e();
                gf5Var.r = null;
                ee5Var.r = false;
                if (!gf5Var.b) {
                    gf5Var.d();
                    gf5Var.E = null;
                    gf5Var.d = 0L;
                }
                gf5Var.c = gf5Var.b ? 1.0f : 0.0f;
                gf5Var.j();
                gf5Var.g(false);
                if (!gf5Var.b) {
                    gf5Var.l0.setVisibility(8);
                    gf5Var.m0.setVisibility(8);
                    gf5Var.f0.setVisibility(8);
                    gf5Var.g0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (ee5Var.getParent() != null) {
                    gf5Var.removeView(ee5Var);
                    ee5Var.e();
                    break;
                }
                break;
            default:
                if (ee5Var.getParent() != null) {
                    gf5Var.removeView(ee5Var);
                    ee5Var.e();
                    break;
                }
                break;
        }
    }
}
