// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ok5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pl5 b;

    public /* synthetic */ ok5(pl5 pl5Var, byte b) {
        this.a = b;
        this.b = pl5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pl5 pl5Var = this.b;
        switch (b) {
            case 0:
                pl5Var.N1.setVisibility(4);
                pl5Var.O1.setVisibility(4);
                pl5Var.M1.setVisibility(4);
                break;
            default:
                pl5Var.Z1 = null;
                break;
        }
    }
}
