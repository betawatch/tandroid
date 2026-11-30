// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class tf3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ag3 b;

    public /* synthetic */ tf3(ag3 ag3Var, byte b) {
        this.a = b;
        this.b = ag3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ag3 ag3Var = this.b;
        switch (b) {
            case 0:
                ag3Var.W3 = 1.0f;
                ag3Var.Z3 = null;
                ag3Var.a4 = null;
                ag3Var.b4 = null;
                ag3Var.invalidate();
                break;
            case 1:
                ag3Var.X3 = 1.0f;
                ag3Var.invalidate();
                break;
            default:
                int i = (ag3Var.T2 ? 1 : 0) + (ag3Var.R2 ? 2 : 0) + (ag3Var.S2 ? 4 : 0);
                int i2 = ag3Var.w4;
                if (i2 != i) {
                    ag3Var.I(i2, i);
                } else {
                    ag3Var.A4 = false;
                    ag3Var.y4 = i2;
                }
                ag3Var.invalidate();
                break;
        }
    }
}
