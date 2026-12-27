// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class b49 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g49 b;

    public /* synthetic */ b49(g49 g49Var, byte b) {
        this.a = b;
        this.b = g49Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        g49 g49Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (g49Var.getParent() != null) {
                    ((ViewGroup) g49Var.getParent()).removeView(g49Var);
                    break;
                }
                break;
            case 1:
                if (g49Var.getParent() != null) {
                    ((ViewGroup) g49Var.getParent()).removeView(g49Var);
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                if (g49Var.getParent() != null) {
                    ((ViewGroup) g49Var.getParent()).removeView(g49Var);
                    break;
                }
                break;
        }
    }
}
