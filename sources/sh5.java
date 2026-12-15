// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class sh5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tg5 b;
    public final /* synthetic */ uh5 c;

    public /* synthetic */ sh5(uh5 uh5Var, tg5 tg5Var, byte b) {
        this.a = b;
        this.c = uh5Var;
        this.b = tg5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uh5 uh5Var = this.c;
        tg5 tg5Var = this.b;
        switch (b) {
            case 0:
                uh5Var.O0 = null;
                tg5Var.F = false;
                tg5 tg5Var2 = uh5Var.F;
                if (tg5Var2 != null) {
                    if (tg5Var2.getParent() != null) {
                        uh5Var.removeView(uh5Var.F);
                        uh5Var.F.e();
                    }
                    uh5Var.F = null;
                    break;
                }
                break;
            case 1:
                uh5Var.y.e();
                uh5Var.r = null;
                tg5Var.r = false;
                if (!uh5Var.b) {
                    uh5Var.d();
                    uh5Var.E = null;
                    uh5Var.d = 0L;
                }
                uh5Var.c = uh5Var.b ? 1.0f : 0.0f;
                uh5Var.j();
                uh5Var.g(false);
                if (!uh5Var.b) {
                    uh5Var.l0.setVisibility(8);
                    uh5Var.m0.setVisibility(8);
                    uh5Var.f0.setVisibility(8);
                    uh5Var.g0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (tg5Var.getParent() != null) {
                    uh5Var.removeView(tg5Var);
                    tg5Var.e();
                    break;
                }
                break;
            default:
                if (tg5Var.getParent() != null) {
                    uh5Var.removeView(tg5Var);
                    tg5Var.e();
                    break;
                }
                break;
        }
    }
}
