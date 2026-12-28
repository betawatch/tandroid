// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class jh5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lh5 b;

    public /* synthetic */ jh5(lh5 lh5Var, byte b) {
        this.a = b;
        this.b = lh5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lh5 lh5Var = this.b;
        switch (b) {
            case 0:
                lh5Var.I = false;
                lh5Var.invalidate();
                break;
            case 1:
                kh5 kh5Var = lh5Var.e0;
                float f = lh5Var.c0 ? 0.0f : 1.0f;
                lh5Var.d0 = f;
                kh5Var.setAlpha(f);
                kh5Var.setVisibility(lh5Var.c0 ? 8 : 0);
                lh5Var.a.invalidate();
                break;
            case 2:
                super.onAnimationEnd(animator);
                lh5Var.K0 = null;
                hh5 hh5Var = lh5Var.a;
                hh5Var.setRotationY(0.0f);
                if (!lh5Var.L0) {
                    hh5Var.d.a();
                    break;
                }
                break;
            case 3:
                lh5Var.I = false;
                break;
            default:
                lh5Var.I = false;
                break;
        }
    }
}
