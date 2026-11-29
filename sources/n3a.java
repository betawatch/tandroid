// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class n3a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p3a b;

    public /* synthetic */ n3a(p3a p3aVar, byte b) {
        this.a = b;
        this.b = p3aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p3a p3aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                p3aVar.J = null;
                break;
            case 1:
                super.onAnimationEnd(animator);
                p3aVar.J = null;
                break;
            default:
                super.onAnimationEnd(animator);
                p3aVar.O = 0.0f;
                p3aVar.J = null;
                p3aVar.N = false;
                p3aVar.d(true, false);
                break;
        }
    }
}
