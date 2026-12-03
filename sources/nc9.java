// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class nc9 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ xp c;

    public nc9(xp xpVar, int i, int[] iArr) {
        this.c = xpVar;
        this.a = i;
        this.b = iArr;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        xp xpVar = this.c;
        ((mc9) xpVar.d).scrollBy(0, this.a - this.b[0]);
        xpVar.c = null;
    }
}
