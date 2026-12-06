// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class k64 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n64 b;

    public /* synthetic */ k64(n64 n64Var, byte b) {
        this.a = b;
        this.b = n64Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        n64 n64Var = this.b;
        switch (b) {
            case 0:
                if (animator == n64Var.c0) {
                    n64Var.c0 = null;
                    break;
                }
                break;
            case 1:
                if (animator == n64Var.d0) {
                    n64Var.d0 = null;
                    break;
                }
                break;
            case 2:
                if (animator == n64Var.R) {
                    n64Var.R = null;
                    n64Var.Q = 0.0f;
                    break;
                }
                break;
            case 3:
                if (animator == n64Var.S) {
                    n64Var.S = null;
                    break;
                }
                break;
            default:
                if (!n64Var.n0) {
                    ul.D2(n64Var.J);
                    n64Var.J = null;
                    break;
                }
                break;
        }
    }
}
