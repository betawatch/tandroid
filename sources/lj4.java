// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class lj4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rj4 b;

    public /* synthetic */ lj4(rj4 rj4Var, byte b) {
        this.a = b;
        this.b = rj4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rj4 rj4Var = this.b;
        switch (b) {
            case 0:
                if (rj4Var.D0 == animator) {
                    rj4Var.D0 = null;
                    break;
                }
                break;
            default:
                rj4Var.W = rj4Var.e0;
                rj4Var.d0 = rj4Var.h0;
                rj4Var.a0 = rj4Var.f0;
                rj4Var.b0 = rj4Var.g0;
                rj4Var.e0 = -1;
                rj4Var.f0 = -1;
                rj4Var.g0 = -1;
                rj4Var.h0 = -1;
                break;
        }
    }
}
