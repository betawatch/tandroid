// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class gx4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jx4 b;

    public /* synthetic */ gx4(jx4 jx4Var, byte b) {
        this.a = b;
        this.b = jx4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jx4 jx4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                jx4Var.b.d = 0.0f;
                jx4Var.e0 = null;
                jx4Var.j(jx4Var.M);
                break;
            case 1:
                super.onAnimationEnd(animator);
                jx4Var.b.d = 0.0f;
                jx4Var.e0 = null;
                jx4Var.j(jx4Var.M);
                break;
            case 2:
                super.onAnimationEnd(animator);
                jx4Var.b.d = 0.0f;
                jx4Var.e0 = null;
                jx4Var.j(jx4Var.M);
                break;
            default:
                super.onAnimationEnd(animator);
                jx4Var.b.d = 0.0f;
                jx4Var.e0 = null;
                jx4Var.j(jx4Var.M);
                break;
        }
    }
}
