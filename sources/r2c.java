// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class r2c extends AnimatorListenerAdapter {
    public final /* synthetic */ k3c a;

    public r2c(k3c k3cVar) {
        this.a = k3cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        k3c k3cVar = this.a;
        if (k3cVar.Y0 == null) {
            k3cVar.L0[0].setVisibility(4);
        }
    }
}
