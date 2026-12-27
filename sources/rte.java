// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class rte extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tte b;

    public /* synthetic */ rte(tte tteVar, byte b) {
        this.a = b;
        this.b = tteVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tte tteVar = this.b;
        switch (b) {
            case 0:
                tteVar.r = 0;
                tteVar.invalidate();
                break;
            default:
                tteVar.s = 0;
                tteVar.invalidate();
                break;
        }
    }
}
