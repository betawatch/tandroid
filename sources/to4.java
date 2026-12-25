// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class to4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ap4 b;

    public /* synthetic */ to4(ap4 ap4Var, byte b) {
        this.a = b;
        this.b = ap4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ap4 ap4Var = this.b;
        switch (b) {
            case 0:
                if (ap4Var.G0 == animator) {
                    ap4Var.G0 = null;
                    break;
                }
                break;
            default:
                ap4Var.c0 = ap4Var.h0;
                ap4Var.g0 = ap4Var.k0;
                ap4Var.d0 = ap4Var.i0;
                ap4Var.e0 = ap4Var.j0;
                ap4Var.h0 = -1;
                ap4Var.i0 = -1;
                ap4Var.j0 = -1;
                ap4Var.k0 = -1;
                break;
        }
    }
}
