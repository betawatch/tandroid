// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
