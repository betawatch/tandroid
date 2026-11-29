// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ba5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ db5 b;

    public /* synthetic */ ba5(db5 db5Var, byte b) {
        this.a = b;
        this.b = db5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        db5 db5Var = this.b;
        switch (b) {
            case 0:
                db5Var.O1.setVisibility(4);
                db5Var.P1.setVisibility(4);
                db5Var.N1.setVisibility(4);
                break;
            default:
                db5Var.a2 = null;
                break;
        }
    }
}
