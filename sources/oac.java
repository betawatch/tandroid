// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class oac extends AnimatorListenerAdapter {
    public final /* synthetic */ hbc a;

    public oac(hbc hbcVar) {
        this.a = hbcVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        hbc hbcVar = this.a;
        if (hbcVar.b1 == null) {
            hbcVar.O0[0].setVisibility(4);
        }
    }
}
