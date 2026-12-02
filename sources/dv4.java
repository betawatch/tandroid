// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class dv4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gv4 b;

    public /* synthetic */ dv4(gv4 gv4Var, byte b) {
        this.a = b;
        this.b = gv4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gv4 gv4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                gv4Var.b.d = 0.0f;
                gv4Var.e0 = null;
                gv4Var.j(gv4Var.M);
                break;
            case 1:
                super.onAnimationEnd(animator);
                gv4Var.b.d = 0.0f;
                gv4Var.e0 = null;
                gv4Var.j(gv4Var.M);
                break;
            case 2:
                super.onAnimationEnd(animator);
                gv4Var.b.d = 0.0f;
                gv4Var.e0 = null;
                gv4Var.j(gv4Var.M);
                break;
            default:
                super.onAnimationEnd(animator);
                gv4Var.b.d = 0.0f;
                gv4Var.e0 = null;
                gv4Var.j(gv4Var.M);
                break;
        }
    }
}
