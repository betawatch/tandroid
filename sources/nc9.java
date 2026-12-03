// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class nc9 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ wp c;

    public nc9(wp wpVar, int i, int[] iArr) {
        this.c = wpVar;
        this.a = i;
        this.b = iArr;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        wp wpVar = this.c;
        ((mc9) wpVar.d).scrollBy(0, this.a - this.b[0]);
        wpVar.c = null;
    }
}
