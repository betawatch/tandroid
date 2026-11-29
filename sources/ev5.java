// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ev5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fv5 b;

    public /* synthetic */ ev5(fv5 fv5Var, byte b) {
        this.a = b;
        this.b = fv5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fv5 fv5Var = this.b;
        switch (b) {
            case 0:
                fv5Var.e.X1 = null;
                fv5Var.requestLayout();
                break;
            default:
                fv5Var.e.X1 = null;
                fv5Var.a = false;
                break;
        }
    }
}
