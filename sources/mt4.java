// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class mt4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt4 b;

    public /* synthetic */ mt4(nt4 nt4Var, byte b) {
        this.a = b;
        this.b = nt4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nt4 nt4Var = this.b;
        switch (b) {
            case 0:
                es7.f(nt4Var.r.a).j(nt4Var.f);
                nt4Var.requestLayout();
                break;
            default:
                nt4Var.d = null;
                nt4Var.a = null;
                nt4Var.b = false;
                break;
        }
    }
}
