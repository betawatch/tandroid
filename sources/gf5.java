// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class gf5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ge5 b;
    public final /* synthetic */ if5 c;

    public /* synthetic */ gf5(if5 if5Var, ge5 ge5Var, byte b) {
        this.a = b;
        this.c = if5Var;
        this.b = ge5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        if5 if5Var = this.c;
        ge5 ge5Var = this.b;
        switch (b) {
            case 0:
                if5Var.O0 = null;
                ge5Var.F = false;
                ge5 ge5Var2 = if5Var.F;
                if (ge5Var2 != null) {
                    if (ge5Var2.getParent() != null) {
                        if5Var.removeView(if5Var.F);
                        if5Var.F.e();
                    }
                    if5Var.F = null;
                    break;
                }
                break;
            case 1:
                if5Var.y.e();
                if5Var.r = null;
                ge5Var.r = false;
                if (!if5Var.b) {
                    if5Var.d();
                    if5Var.E = null;
                    if5Var.d = 0L;
                }
                if5Var.c = if5Var.b ? 1.0f : 0.0f;
                if5Var.j();
                if5Var.g(false);
                if (!if5Var.b) {
                    if5Var.l0.setVisibility(8);
                    if5Var.m0.setVisibility(8);
                    if5Var.f0.setVisibility(8);
                    if5Var.g0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (ge5Var.getParent() != null) {
                    if5Var.removeView(ge5Var);
                    ge5Var.e();
                    break;
                }
                break;
            default:
                if (ge5Var.getParent() != null) {
                    if5Var.removeView(ge5Var);
                    ge5Var.e();
                    break;
                }
                break;
        }
    }
}
