// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rk3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk3 b;

    public /* synthetic */ rk3(yk3 yk3Var, byte b) {
        this.a = b;
        this.b = yk3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yk3 yk3Var = this.b;
        switch (b) {
            case 0:
                yk3Var.Y3 = 1.0f;
                yk3Var.b4 = null;
                yk3Var.c4 = null;
                yk3Var.d4 = null;
                yk3Var.invalidate();
                break;
            case 1:
                yk3Var.Z3 = 1.0f;
                yk3Var.invalidate();
                break;
            default:
                int i = (yk3Var.V2 ? 1 : 0) + (yk3Var.T2 ? 2 : 0) + (yk3Var.U2 ? 4 : 0);
                int i2 = yk3Var.y4;
                if (i2 != i) {
                    yk3Var.D(i2, i);
                } else {
                    yk3Var.C4 = false;
                    yk3Var.A4 = i2;
                }
                yk3Var.invalidate();
                break;
        }
    }
}
