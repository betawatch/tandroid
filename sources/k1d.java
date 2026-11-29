// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class k1d extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l1d b;

    public /* synthetic */ k1d(l1d l1dVar, byte b) {
        this.a = b;
        this.b = l1dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l1d l1dVar = this.b;
        switch (b) {
            case 0:
                l1dVar.E = null;
                break;
            default:
                l1dVar.E = null;
                break;
        }
    }
}
