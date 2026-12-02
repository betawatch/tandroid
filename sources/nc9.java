// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
