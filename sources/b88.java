// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class b88 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f98 b;

    public /* synthetic */ b88(f98 f98Var, byte b) {
        this.a = b;
        this.b = f98Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        g88 g88Var;
        Runnable runnable;
        byte b = this.a;
        f98 f98Var = this.b;
        switch (b) {
            case 0:
                f98Var.X2 = 0.0f;
                f98Var.V2.setAlpha(1.0f);
                f98Var.V2.setVisibility(8);
                f98Var.V2.k();
                break;
            default:
                super.onAnimationEnd(animator);
                f98Var.r2.e();
                f98Var.l2 = f98Var.S1;
                d88 d88Var = f98Var.F1;
                if (d88Var != null && (runnable = d88Var.x) != null) {
                    runnable.run();
                    d88Var.x = null;
                }
                if (f98Var.o1 && !f98Var.Z1) {
                    v9b v9bVar = ((n9b) f98Var.u1).d;
                    if (v9bVar.y) {
                        v9bVar.y = false;
                        v9bVar.U();
                    }
                }
                if (!f98Var.Z1 && (g88Var = f98Var.H2) != null) {
                    g88Var.setVisibility(8);
                }
                f98Var.z2 = true;
                f98Var.invalidate();
                break;
        }
    }
}
