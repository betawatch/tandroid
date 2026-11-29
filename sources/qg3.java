// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qg3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xg3 b;

    public /* synthetic */ qg3(xg3 xg3Var, byte b) {
        this.a = b;
        this.b = xg3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xg3 xg3Var = this.b;
        switch (b) {
            case 0:
                xg3Var.W3 = 1.0f;
                xg3Var.Z3 = null;
                xg3Var.a4 = null;
                xg3Var.b4 = null;
                xg3Var.invalidate();
                break;
            case 1:
                xg3Var.X3 = 1.0f;
                xg3Var.invalidate();
                break;
            default:
                int i = (xg3Var.T2 ? 1 : 0) + (xg3Var.R2 ? 2 : 0) + (xg3Var.S2 ? 4 : 0);
                int i2 = xg3Var.w4;
                if (i2 != i) {
                    xg3Var.I(i2, i);
                } else {
                    xg3Var.A4 = false;
                    xg3Var.y4 = i2;
                }
                xg3Var.invalidate();
                break;
        }
    }
}
