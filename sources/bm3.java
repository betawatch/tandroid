// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class bm3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ zc9 b;
    public final /* synthetic */ View c;
    public final /* synthetic */ ViewPropertyAnimator d;
    public final /* synthetic */ xi3 e;

    public bm3(xi3 xi3Var, zc9 zc9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = xi3Var;
        this.b = zc9Var;
        this.d = viewPropertyAnimator;
        this.c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                this.c.setAlpha(1.0f);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zc9 zc9Var = this.b;
        xi3 xi3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.c.setAlpha(1.0f);
                xi3Var.d(zc9Var);
                xi3Var.x.remove(zc9Var);
                xi3Var.A();
                break;
            default:
                viewPropertyAnimator.setListener(null);
                xi3Var.u(zc9Var);
                xi3Var.v.remove(zc9Var);
                xi3Var.A();
                View view = zc9Var.a;
                if (view instanceof tg3) {
                    ((tg3) view).setMoving(false);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                this.e.y();
                break;
        }
    }

    public bm3(xi3 xi3Var, zc9 zc9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = xi3Var;
        this.b = zc9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }
}
