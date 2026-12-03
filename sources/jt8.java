// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class jt8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt8 b;

    public /* synthetic */ jt8(nt8 nt8Var, byte b) {
        this.a = b;
        this.b = nt8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nt8 nt8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (nt8Var.getParent() != null) {
                    ((ViewGroup) nt8Var.getParent()).removeView(nt8Var);
                    break;
                }
                break;
            case 1:
                if (nt8Var.getParent() != null) {
                    ((ViewGroup) nt8Var.getParent()).removeView(nt8Var);
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                if (nt8Var.getParent() != null) {
                    ((ViewGroup) nt8Var.getParent()).removeView(nt8Var);
                    break;
                }
                break;
        }
    }
}
