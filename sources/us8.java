// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
