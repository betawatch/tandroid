// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class a59 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f59 b;

    public /* synthetic */ a59(f59 f59Var, byte b) {
        this.a = b;
        this.b = f59Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        f59 f59Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (f59Var.getParent() != null) {
                    ((ViewGroup) f59Var.getParent()).removeView(f59Var);
                    break;
                }
                break;
            case 1:
                if (f59Var.getParent() != null) {
                    ((ViewGroup) f59Var.getParent()).removeView(f59Var);
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                if (f59Var.getParent() != null) {
                    ((ViewGroup) f59Var.getParent()).removeView(f59Var);
                    break;
                }
                break;
        }
    }
}
