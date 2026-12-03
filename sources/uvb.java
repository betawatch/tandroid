// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class uvb extends AnimatorListenerAdapter {
    public final /* synthetic */ nwb a;

    public uvb(nwb nwbVar) {
        this.a = nwbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        nwb nwbVar = this.a;
        if (nwbVar.Y0 == null) {
            nwbVar.L0[0].setVisibility(4);
        }
    }
}
