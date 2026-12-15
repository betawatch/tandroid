// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class d0c extends AnimatorListenerAdapter {
    public final /* synthetic */ w0c a;

    public d0c(w0c w0cVar) {
        this.a = w0cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        w0c w0cVar = this.a;
        if (w0cVar.Y0 == null) {
            w0cVar.L0[0].setVisibility(4);
        }
    }
}
