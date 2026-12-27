// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class hk5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pm5 b;
    public final /* synthetic */ pl5 c;

    public /* synthetic */ hk5(pl5 pl5Var, pm5 pm5Var, byte b) {
        this.a = b;
        this.c = pl5Var;
        this.b = pm5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pl5 pl5Var = this.c;
        pm5 pm5Var = this.b;
        switch (b) {
            case 0:
                if (pm5Var.getParent() != null) {
                    pl5Var.b.removeView(pm5Var);
                    break;
                }
                break;
            default:
                if (pm5Var.getParent() != null) {
                    pl5Var.b.removeView(pm5Var);
                    break;
                }
                break;
        }
    }
}
