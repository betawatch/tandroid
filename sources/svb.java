// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
