// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class gh3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nh3 b;

    public /* synthetic */ gh3(nh3 nh3Var, byte b) {
        this.a = b;
        this.b = nh3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nh3 nh3Var = this.b;
        switch (b) {
            case 0:
                nh3Var.W3 = 1.0f;
                nh3Var.Z3 = null;
                nh3Var.a4 = null;
                nh3Var.b4 = null;
                nh3Var.invalidate();
                break;
            case 1:
                nh3Var.X3 = 1.0f;
                nh3Var.invalidate();
                break;
            default:
                int i = (nh3Var.T2 ? 1 : 0) + (nh3Var.R2 ? 2 : 0) + (nh3Var.S2 ? 4 : 0);
                int i2 = nh3Var.w4;
                if (i2 != i) {
                    nh3Var.J(i2, i);
                } else {
                    nh3Var.A4 = false;
                    nh3Var.y4 = i2;
                }
                nh3Var.invalidate();
                break;
        }
    }
}
