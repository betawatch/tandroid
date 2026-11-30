// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ki5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oi5 b;

    public /* synthetic */ ki5(oi5 oi5Var, byte b) {
        this.a = b;
        this.b = oi5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        oi5 oi5Var = this.b;
        switch (b) {
            case 0:
                oi5Var.d = null;
                ub5 ub5Var = new ub5(this, (byte) 8);
                oi5Var.e = ub5Var;
                hl.e3(ub5Var, oi5Var.w);
                break;
            default:
                oi5Var.setVisibility(4);
                oi5Var.c = null;
                oi5Var.d = null;
                break;
        }
    }
}
