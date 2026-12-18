// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class pk8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xl8 b;

    public /* synthetic */ pk8(xl8 xl8Var, byte b) {
        this.a = b;
        this.b = xl8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        tk8 tk8Var;
        Runnable runnable;
        byte b = this.a;
        xl8 xl8Var = this.b;
        switch (b) {
            case 0:
                xl8Var.X2 = 0.0f;
                xl8Var.V2.setAlpha(1.0f);
                xl8Var.V2.setVisibility(8);
                xl8Var.V2.k();
                break;
            default:
                super.onAnimationEnd(animator);
                xl8Var.r2.e();
                xl8Var.l2 = xl8Var.S1;
                rk8 rk8Var = xl8Var.F1;
                if (rk8Var != null && (runnable = rk8Var.x) != null) {
                    runnable.run();
                    rk8Var.x = null;
                }
                if (xl8Var.o1 && !xl8Var.Z1) {
                    kub kubVar = ((bub) xl8Var.u1).d;
                    if (kubVar.y) {
                        kubVar.y = false;
                        kubVar.U();
                    }
                }
                if (!xl8Var.Z1 && (tk8Var = xl8Var.H2) != null) {
                    tk8Var.setVisibility(8);
                }
                xl8Var.z2 = true;
                xl8Var.invalidate();
                break;
        }
    }
}
