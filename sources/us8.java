// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class us8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ys8 b;

    public /* synthetic */ us8(ys8 ys8Var, byte b) {
        this.a = b;
        this.b = ys8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ys8 ys8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (ys8Var.getParent() != null) {
                    ((ViewGroup) ys8Var.getParent()).removeView(ys8Var);
                    break;
                }
                break;
            case 1:
                if (ys8Var.getParent() != null) {
                    ((ViewGroup) ys8Var.getParent()).removeView(ys8Var);
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                if (ys8Var.getParent() != null) {
                    ((ViewGroup) ys8Var.getParent()).removeView(ys8Var);
                    break;
                }
                break;
        }
    }
}
