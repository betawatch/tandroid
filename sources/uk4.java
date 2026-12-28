// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class uk4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bl4 b;

    public /* synthetic */ uk4(bl4 bl4Var, byte b) {
        this.a = b;
        this.b = bl4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bl4 bl4Var = this.b;
        switch (b) {
            case 0:
                if (bl4Var.G0 == animator) {
                    bl4Var.G0 = null;
                    break;
                }
                break;
            default:
                bl4Var.c0 = bl4Var.h0;
                bl4Var.g0 = bl4Var.k0;
                bl4Var.d0 = bl4Var.i0;
                bl4Var.e0 = bl4Var.j0;
                bl4Var.h0 = -1;
                bl4Var.i0 = -1;
                bl4Var.j0 = -1;
                bl4Var.k0 = -1;
                break;
        }
    }
}
