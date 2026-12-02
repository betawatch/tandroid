// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
