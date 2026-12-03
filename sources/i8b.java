// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class i8b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j8b b;

    public /* synthetic */ i8b(j8b j8bVar, byte b) {
        this.a = b;
        this.b = j8bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j8b j8bVar = this.b;
        switch (b) {
            case 0:
                j8bVar.E = 1.0f;
                j8bVar.invalidate();
                j8bVar.H = null;
                break;
            case 1:
                j8bVar.m(((Float) j8bVar.w.getAnimatedValue()).floatValue());
                j8bVar.w = null;
                break;
            default:
                super.onAnimationEnd(animator);
                j8bVar.G = null;
                break;
        }
    }
}
