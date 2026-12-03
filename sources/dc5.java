// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class dc5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fd5 b;

    public /* synthetic */ dc5(fd5 fd5Var, byte b) {
        this.a = b;
        this.b = fd5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fd5 fd5Var = this.b;
        switch (b) {
            case 0:
                fd5Var.K1.setVisibility(4);
                fd5Var.L1.setVisibility(4);
                fd5Var.J1.setVisibility(4);
                break;
            default:
                fd5Var.W1 = null;
                break;
        }
    }
}
