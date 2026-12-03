// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class tvb extends AnimatorListenerAdapter {
    public final /* synthetic */ nwb a;

    public tvb(nwb nwbVar) {
        this.a = nwbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        nwb nwbVar = this.a;
        nwbVar.L0[nwbVar.Y0 != null ? (char) 0 : (char) 2].setVisibility(4);
    }
}
