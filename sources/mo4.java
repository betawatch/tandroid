// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mo4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ so4 b;

    public /* synthetic */ mo4(so4 so4Var, byte b) {
        this.a = b;
        this.b = so4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        so4 so4Var = this.b;
        switch (b) {
            case 0:
                if (so4Var.G0 == animator) {
                    so4Var.G0 = null;
                    break;
                }
                break;
            default:
                so4Var.c0 = so4Var.h0;
                so4Var.g0 = so4Var.k0;
                so4Var.d0 = so4Var.i0;
                so4Var.e0 = so4Var.j0;
                so4Var.h0 = -1;
                so4Var.i0 = -1;
                so4Var.j0 = -1;
                so4Var.k0 = -1;
                break;
        }
    }
}
