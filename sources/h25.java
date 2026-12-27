// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class h25 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k25 b;

    public /* synthetic */ h25(k25 k25Var, byte b) {
        this.a = b;
        this.b = k25Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k25 k25Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                k25Var.b.d = 0.0f;
                k25Var.h0 = null;
                k25Var.j(k25Var.P);
                break;
            case 1:
                super.onAnimationEnd(animator);
                k25Var.b.d = 0.0f;
                k25Var.h0 = null;
                k25Var.j(k25Var.P);
                break;
            case 2:
                super.onAnimationEnd(animator);
                k25Var.b.d = 0.0f;
                k25Var.h0 = null;
                k25Var.j(k25Var.P);
                break;
            default:
                super.onAnimationEnd(animator);
                k25Var.b.d = 0.0f;
                k25Var.h0 = null;
                k25Var.j(k25Var.P);
                break;
        }
    }
}
