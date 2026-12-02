// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class gb4 extends AnimatorListenerAdapter {
    public final /* synthetic */ ib4 a;

    public gb4(ib4 ib4Var) {
        this.a = ib4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ib4 ib4Var = this.a;
        if (ib4Var.r) {
            ib4Var.d.setVisibility(4);
        } else {
            ib4Var.e.setVisibility(4);
        }
    }
}
