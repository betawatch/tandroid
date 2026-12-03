// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ra9 extends AnimatorListenerAdapter {
    public final /* synthetic */ qa9 a;
    public final /* synthetic */ sa9 b;

    public ra9(sa9 sa9Var, qa9 qa9Var) {
        this.b = sa9Var;
        this.a = qa9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        qa9 qa9Var = this.a;
        qa9Var.setLayerType(0, null);
        this.b.d.removeView(qa9Var);
    }
}
