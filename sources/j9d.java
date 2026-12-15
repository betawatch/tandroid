// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class j9d extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k9d b;

    public /* synthetic */ j9d(k9d k9dVar, byte b) {
        this.a = b;
        this.b = k9dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k9d k9dVar = this.b;
        switch (b) {
            case 0:
                k9dVar.E = null;
                break;
            default:
                k9dVar.E = null;
                break;
        }
    }
}
