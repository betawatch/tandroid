// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class h0c extends AnimatorListenerAdapter {
    public final /* synthetic */ a1c a;

    public h0c(a1c a1cVar) {
        this.a = a1cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a1c a1cVar = this.a;
        if (a1cVar.Y0 == null) {
            a1cVar.L0[0].setVisibility(4);
        }
    }
}
