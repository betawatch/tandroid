// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class qh3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xh3 b;

    public /* synthetic */ qh3(xh3 xh3Var, byte b) {
        this.a = b;
        this.b = xh3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xh3 xh3Var = this.b;
        switch (b) {
            case 0:
                xh3Var.V3 = 1.0f;
                xh3Var.Y3 = null;
                xh3Var.Z3 = null;
                xh3Var.a4 = null;
                xh3Var.invalidate();
                break;
            case 1:
                xh3Var.W3 = 1.0f;
                xh3Var.invalidate();
                break;
            default:
                int i = (xh3Var.S2 ? 1 : 0) + (xh3Var.Q2 ? 2 : 0) + (xh3Var.R2 ? 4 : 0);
                int i2 = xh3Var.v4;
                if (i2 != i) {
                    xh3Var.E(i2, i);
                } else {
                    xh3Var.z4 = false;
                    xh3Var.x4 = i2;
                }
                xh3Var.invalidate();
                break;
        }
    }
}
