// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qf3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xf3 b;

    public /* synthetic */ qf3(xf3 xf3Var, byte b) {
        this.a = b;
        this.b = xf3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xf3 xf3Var = this.b;
        switch (b) {
            case 0:
                xf3Var.W3 = 1.0f;
                xf3Var.Z3 = null;
                xf3Var.a4 = null;
                xf3Var.b4 = null;
                xf3Var.invalidate();
                break;
            case 1:
                xf3Var.X3 = 1.0f;
                xf3Var.invalidate();
                break;
            default:
                int i = (xf3Var.T2 ? 1 : 0) + (xf3Var.R2 ? 2 : 0) + (xf3Var.S2 ? 4 : 0);
                int i2 = xf3Var.w4;
                if (i2 != i) {
                    xf3Var.I(i2, i);
                } else {
                    xf3Var.A4 = false;
                    xf3Var.y4 = i2;
                }
                xf3Var.invalidate();
                break;
        }
    }
}
