// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class kw5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lw5 b;

    public /* synthetic */ kw5(lw5 lw5Var, byte b) {
        this.a = b;
        this.b = lw5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lw5 lw5Var = this.b;
        switch (b) {
            case 0:
                lw5Var.e.T1 = null;
                lw5Var.requestLayout();
                break;
            default:
                lw5Var.e.T1 = null;
                lw5Var.a = false;
                break;
        }
    }
}
