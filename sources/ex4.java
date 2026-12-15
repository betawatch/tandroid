// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ex4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hx4 b;

    public /* synthetic */ ex4(hx4 hx4Var, byte b) {
        this.a = b;
        this.b = hx4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hx4 hx4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                hx4Var.b.d = 0.0f;
                hx4Var.e0 = null;
                hx4Var.j(hx4Var.M);
                break;
            case 1:
                super.onAnimationEnd(animator);
                hx4Var.b.d = 0.0f;
                hx4Var.e0 = null;
                hx4Var.j(hx4Var.M);
                break;
            case 2:
                super.onAnimationEnd(animator);
                hx4Var.b.d = 0.0f;
                hx4Var.e0 = null;
                hx4Var.j(hx4Var.M);
                break;
            default:
                super.onAnimationEnd(animator);
                hx4Var.b.d = 0.0f;
                hx4Var.e0 = null;
                hx4Var.j(hx4Var.M);
                break;
        }
    }
}
