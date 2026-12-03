// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ri8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ si8 b;

    public /* synthetic */ ri8(si8 si8Var, byte b) {
        this.a = b;
        this.b = si8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        si8 si8Var = this.b;
        switch (b) {
            case 0:
                si8Var.a.n.setVisibility(8);
                break;
            default:
                si8Var.a.h.setVisibility(8);
                break;
        }
    }
}
