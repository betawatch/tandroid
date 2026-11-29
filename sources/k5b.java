// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class k5b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l5b b;

    public /* synthetic */ k5b(l5b l5bVar, byte b) {
        this.a = b;
        this.b = l5bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l5b l5bVar = this.b;
        switch (b) {
            case 0:
                l5bVar.E = 1.0f;
                l5bVar.invalidate();
                l5bVar.H = null;
                break;
            case 1:
                l5bVar.m(((Float) l5bVar.w.getAnimatedValue()).floatValue());
                l5bVar.w = null;
                break;
            default:
                super.onAnimationEnd(animator);
                l5bVar.G = null;
                break;
        }
    }
}
