// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class di3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ki3 b;

    public /* synthetic */ di3(ki3 ki3Var, byte b) {
        this.a = b;
        this.b = ki3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ki3 ki3Var = this.b;
        switch (b) {
            case 0:
                ki3Var.V3 = 1.0f;
                ki3Var.Y3 = null;
                ki3Var.Z3 = null;
                ki3Var.a4 = null;
                ki3Var.invalidate();
                break;
            case 1:
                ki3Var.W3 = 1.0f;
                ki3Var.invalidate();
                break;
            default:
                int i = (ki3Var.S2 ? 1 : 0) + (ki3Var.Q2 ? 2 : 0) + (ki3Var.R2 ? 4 : 0);
                int i2 = ki3Var.v4;
                if (i2 != i) {
                    ki3Var.H(i2, i);
                } else {
                    ki3Var.z4 = false;
                    ki3Var.x4 = i2;
                }
                ki3Var.invalidate();
                break;
        }
    }
}
