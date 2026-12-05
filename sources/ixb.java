// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ixb extends AnimatorListenerAdapter {
    public final /* synthetic */ cyb a;

    public ixb(cyb cybVar) {
        this.a = cybVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        cyb cybVar = this.a;
        cybVar.L0[cybVar.Y0 != null ? (char) 0 : (char) 2].setVisibility(4);
    }
}
