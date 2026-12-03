// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class mc9 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ wp c;

    public mc9(wp wpVar, int i, int[] iArr) {
        this.c = wpVar;
        this.a = i;
        this.b = iArr;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        wp wpVar = this.c;
        ((lc9) wpVar.d).scrollBy(0, this.a - this.b[0]);
        wpVar.c = null;
    }
}
