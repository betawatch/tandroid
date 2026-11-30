// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class utb extends AnimatorListenerAdapter {
    public final /* synthetic */ nub a;

    public utb(nub nubVar) {
        this.a = nubVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        nub nubVar = this.a;
        if (nubVar.Y0 == null) {
            nubVar.L0[0].setVisibility(4);
        }
    }
}
