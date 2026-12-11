// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class gyb extends AnimatorListenerAdapter {
    public final /* synthetic */ zyb a;

    public gyb(zyb zybVar) {
        this.a = zybVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        zyb zybVar = this.a;
        if (zybVar.Y0 == null) {
            zybVar.L0[0].setVisibility(4);
        }
    }
}
