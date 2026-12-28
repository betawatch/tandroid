// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qi3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xi3 b;

    public /* synthetic */ qi3(xi3 xi3Var, byte b) {
        this.a = b;
        this.b = xi3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xi3 xi3Var = this.b;
        switch (b) {
            case 0:
                xi3Var.Z3 = 1.0f;
                xi3Var.c4 = null;
                xi3Var.d4 = null;
                xi3Var.e4 = null;
                xi3Var.invalidate();
                break;
            case 1:
                xi3Var.a4 = 1.0f;
                xi3Var.invalidate();
                break;
            default:
                int i = (xi3Var.W2 ? 1 : 0) + (xi3Var.U2 ? 2 : 0) + (xi3Var.V2 ? 4 : 0);
                int i2 = xi3Var.z4;
                if (i2 != i) {
                    xi3Var.D(i2, i);
                } else {
                    xi3Var.D4 = false;
                    xi3Var.B4 = i2;
                }
                xi3Var.invalidate();
                break;
        }
    }
}
