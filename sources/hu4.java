// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hu4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku4 b;

    public /* synthetic */ hu4(ku4 ku4Var, byte b) {
        this.a = b;
        this.b = ku4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ku4 ku4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ku4Var.b.d = 0.0f;
                ku4Var.e0 = null;
                ku4Var.j(ku4Var.M);
                break;
            case 1:
                super.onAnimationEnd(animator);
                ku4Var.b.d = 0.0f;
                ku4Var.e0 = null;
                ku4Var.j(ku4Var.M);
                break;
            case 2:
                super.onAnimationEnd(animator);
                ku4Var.b.d = 0.0f;
                ku4Var.e0 = null;
                ku4Var.j(ku4Var.M);
                break;
            default:
                super.onAnimationEnd(animator);
                ku4Var.b.d = 0.0f;
                ku4Var.e0 = null;
                ku4Var.j(ku4Var.M);
                break;
        }
    }
}
