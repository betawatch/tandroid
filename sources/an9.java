// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class an9 extends AnimatorListenerAdapter {
    public final /* synthetic */ zm9 a;
    public final /* synthetic */ bn9 b;

    public an9(bn9 bn9Var, zm9 zm9Var) {
        this.b = bn9Var;
        this.a = zm9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        zm9 zm9Var = this.a;
        zm9Var.setLayerType(0, null);
        this.b.d.removeView(zm9Var);
    }
}
