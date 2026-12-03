// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class tvb extends AnimatorListenerAdapter {
    public final /* synthetic */ mwb a;

    public tvb(mwb mwbVar) {
        this.a = mwbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        mwb mwbVar = this.a;
        if (mwbVar.Y0 == null) {
            mwbVar.L0[0].setVisibility(4);
        }
    }
}
