// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class svb extends AnimatorListenerAdapter {
    public final /* synthetic */ mwb a;

    public svb(mwb mwbVar) {
        this.a = mwbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        mwb mwbVar = this.a;
        mwbVar.L0[mwbVar.Y0 != null ? (char) 0 : (char) 2].setVisibility(4);
    }
}
