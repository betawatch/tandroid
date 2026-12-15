// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class f9d extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g9d b;

    public /* synthetic */ f9d(g9d g9dVar, byte b) {
        this.a = b;
        this.b = g9dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        g9d g9dVar = this.b;
        switch (b) {
            case 0:
                g9dVar.E = null;
                break;
            default:
                g9dVar.E = null;
                break;
        }
    }
}
