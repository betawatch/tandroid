// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class b61 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c61 b;

    public /* synthetic */ b61(c61 c61Var, byte b) {
        this.a = b;
        this.b = c61Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        c61 c61Var = this.b;
        switch (b) {
            case 0:
                c61Var.N = false;
                c61Var.e.t(null, false, true);
                break;
            default:
                c61Var.U = 1.0f;
                c61Var.invalidate();
                break;
        }
    }
}
