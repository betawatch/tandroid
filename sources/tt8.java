// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class tt8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut8 b;

    public /* synthetic */ tt8(ut8 ut8Var, byte b) {
        this.a = b;
        this.b = ut8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ut8 ut8Var = this.b;
        switch (b) {
            case 0:
                ut8Var.h = false;
                ut8Var.a = ut8Var.c;
                ut8Var.invalidate();
                int i = ut8Var.N;
                if (i >= 0) {
                    ut8Var.b(i);
                    ut8Var.N = -1;
                    break;
                }
                break;
            default:
                ut8Var.n = false;
                ut8Var.h = false;
                ut8Var.invalidate();
                int i2 = ut8Var.N;
                if (i2 >= 0) {
                    ut8Var.b(i2);
                    ut8Var.N = -1;
                }
                ut8Var.a();
                break;
        }
    }
}
