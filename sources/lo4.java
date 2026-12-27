// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lo4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ro4 b;

    public /* synthetic */ lo4(ro4 ro4Var, byte b) {
        this.a = b;
        this.b = ro4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ro4 ro4Var = this.b;
        switch (b) {
            case 0:
                if (ro4Var.G0 == animator) {
                    ro4Var.G0 = null;
                    break;
                }
                break;
            default:
                ro4Var.c0 = ro4Var.h0;
                ro4Var.g0 = ro4Var.k0;
                ro4Var.d0 = ro4Var.i0;
                ro4Var.e0 = ro4Var.j0;
                ro4Var.h0 = -1;
                ro4Var.i0 = -1;
                ro4Var.j0 = -1;
                ro4Var.k0 = -1;
                break;
        }
    }
}
