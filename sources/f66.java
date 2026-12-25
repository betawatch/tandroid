// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class f66 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g66 b;

    public /* synthetic */ f66(g66 g66Var, byte b) {
        this.a = b;
        this.b = g66Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        g66 g66Var = this.b;
        switch (b) {
            case 0:
                g66Var.e.W1 = null;
                g66Var.requestLayout();
                break;
            default:
                g66Var.e.W1 = null;
                g66Var.a = false;
                break;
        }
    }
}
