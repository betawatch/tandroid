// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mu8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nu8 b;

    public /* synthetic */ mu8(nu8 nu8Var, byte b) {
        this.a = b;
        this.b = nu8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nu8 nu8Var = this.b;
        switch (b) {
            case 0:
                nu8Var.a.n.setVisibility(8);
                break;
            default:
                nu8Var.a.h.setVisibility(8);
                break;
        }
    }
}
