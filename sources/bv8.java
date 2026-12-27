// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bv8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv8 b;

    public /* synthetic */ bv8(cv8 cv8Var, byte b) {
        this.a = b;
        this.b = cv8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cv8 cv8Var = this.b;
        switch (b) {
            case 0:
                cv8Var.h = false;
                cv8Var.a = cv8Var.c;
                cv8Var.invalidate();
                int i = cv8Var.N;
                if (i >= 0) {
                    cv8Var.b(i);
                    cv8Var.N = -1;
                    break;
                }
                break;
            default:
                cv8Var.n = false;
                cv8Var.h = false;
                cv8Var.invalidate();
                int i2 = cv8Var.N;
                if (i2 >= 0) {
                    cv8Var.b(i2);
                    cv8Var.N = -1;
                }
                cv8Var.a();
                break;
        }
    }
}
