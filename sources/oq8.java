// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class oq8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sq8 b;

    public /* synthetic */ oq8(sq8 sq8Var, byte b) {
        this.a = b;
        this.b = sq8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sq8 sq8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (sq8Var.getParent() != null) {
                    ((ViewGroup) sq8Var.getParent()).removeView(sq8Var);
                    break;
                }
                break;
            case 1:
                if (sq8Var.getParent() != null) {
                    ((ViewGroup) sq8Var.getParent()).removeView(sq8Var);
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                if (sq8Var.getParent() != null) {
                    ((ViewGroup) sq8Var.getParent()).removeView(sq8Var);
                    break;
                }
                break;
        }
    }
}
