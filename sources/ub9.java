// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ub9 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ jp c;

    public ub9(jp jpVar, int i, int[] iArr) {
        this.c = jpVar;
        this.a = i;
        this.b = iArr;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        jp jpVar = this.c;
        ((tb9) jpVar.d).scrollBy(0, this.a - this.b[0]);
        jpVar.c = null;
    }
}
