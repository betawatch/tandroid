// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ol3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vl3 b;

    public /* synthetic */ ol3(vl3 vl3Var, byte b) {
        this.a = b;
        this.b = vl3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vl3 vl3Var = this.b;
        switch (b) {
            case 0:
                vl3Var.Z3 = 1.0f;
                vl3Var.c4 = null;
                vl3Var.d4 = null;
                vl3Var.e4 = null;
                vl3Var.invalidate();
                break;
            case 1:
                vl3Var.a4 = 1.0f;
                vl3Var.invalidate();
                break;
            default:
                int i = (vl3Var.W2 ? 1 : 0) + (vl3Var.U2 ? 2 : 0) + (vl3Var.V2 ? 4 : 0);
                int i2 = vl3Var.z4;
                if (i2 != i) {
                    vl3Var.B(i2, i);
                } else {
                    vl3Var.D4 = false;
                    vl3Var.B4 = i2;
                }
                vl3Var.invalidate();
                break;
        }
    }
}
