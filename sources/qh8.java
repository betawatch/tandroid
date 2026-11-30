// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qh8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rh8 b;

    public /* synthetic */ qh8(rh8 rh8Var, byte b) {
        this.a = b;
        this.b = rh8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rh8 rh8Var = this.b;
        switch (b) {
            case 0:
                rh8Var.h = false;
                rh8Var.a = rh8Var.c;
                rh8Var.invalidate();
                int i = rh8Var.K;
                if (i >= 0) {
                    rh8Var.b(i);
                    rh8Var.K = -1;
                    break;
                }
                break;
            default:
                rh8Var.n = false;
                rh8Var.h = false;
                rh8Var.invalidate();
                int i2 = rh8Var.K;
                if (i2 >= 0) {
                    rh8Var.b(i2);
                    rh8Var.K = -1;
                }
                rh8Var.a();
                break;
        }
    }
}
