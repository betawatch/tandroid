// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class avb extends AnimatorListenerAdapter {
    public final /* synthetic */ uvb a;

    public avb(uvb uvbVar) {
        this.a = uvbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        uvb uvbVar = this.a;
        uvbVar.L0[uvbVar.Y0 != null ? (char) 0 : (char) 2].setVisibility(4);
    }
}
