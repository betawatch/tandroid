// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class s39 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w39 b;

    public /* synthetic */ s39(w39 w39Var, byte b) {
        this.a = b;
        this.b = w39Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w39 w39Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (w39Var.getParent() != null) {
                    ((ViewGroup) w39Var.getParent()).removeView(w39Var);
                    break;
                }
                break;
            case 1:
                if (w39Var.getParent() != null) {
                    ((ViewGroup) w39Var.getParent()).removeView(w39Var);
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                if (w39Var.getParent() != null) {
                    ((ViewGroup) w39Var.getParent()).removeView(w39Var);
                    break;
                }
                break;
        }
    }
}
