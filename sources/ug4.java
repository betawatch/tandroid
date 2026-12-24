// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ug4 extends AnimatorListenerAdapter {
    public final /* synthetic */ wg4 a;

    public ug4(wg4 wg4Var) {
        this.a = wg4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        wg4 wg4Var = this.a;
        if (wg4Var.r) {
            wg4Var.d.setVisibility(4);
        } else {
            wg4Var.e.setVisibility(4);
        }
    }
}
