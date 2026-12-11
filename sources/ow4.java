// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ow4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rw4 b;

    public /* synthetic */ ow4(rw4 rw4Var, byte b) {
        this.a = b;
        this.b = rw4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rw4 rw4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                rw4Var.b.d = 0.0f;
                rw4Var.e0 = null;
                rw4Var.j(rw4Var.M);
                break;
            case 1:
                super.onAnimationEnd(animator);
                rw4Var.b.d = 0.0f;
                rw4Var.e0 = null;
                rw4Var.j(rw4Var.M);
                break;
            case 2:
                super.onAnimationEnd(animator);
                rw4Var.b.d = 0.0f;
                rw4Var.e0 = null;
                rw4Var.j(rw4Var.M);
                break;
            default:
                super.onAnimationEnd(animator);
                rw4Var.b.d = 0.0f;
                rw4Var.e0 = null;
                rw4Var.j(rw4Var.M);
                break;
        }
    }
}
