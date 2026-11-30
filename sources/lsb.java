// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class lsb extends AnimatorListenerAdapter {
    public final /* synthetic */ ftb a;

    public lsb(ftb ftbVar) {
        this.a = ftbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ftb ftbVar = this.a;
        ftbVar.L0[ftbVar.Y0 != null ? (char) 0 : (char) 2].setVisibility(4);
    }
}
