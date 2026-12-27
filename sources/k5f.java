// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class k5f extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l5f b;

    public /* synthetic */ k5f(l5f l5fVar, byte b) {
        this.a = b;
        this.b = l5fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l5f l5fVar = this.b;
        switch (b) {
            case 0:
                l5fVar.H = null;
                break;
            default:
                l5fVar.H = null;
                break;
        }
    }
}
