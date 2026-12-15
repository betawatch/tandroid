// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class qn3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ hh9 b;
    public final /* synthetic */ View c;
    public final /* synthetic */ ViewPropertyAnimator d;
    public final /* synthetic */ nk3 e;

    public qn3(nk3 nk3Var, hh9 hh9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = nk3Var;
        this.b = hh9Var;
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
        hh9 hh9Var = this.b;
        nk3 nk3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.c.setAlpha(1.0f);
                nk3Var.d(hh9Var);
                nk3Var.x.remove(hh9Var);
                nk3Var.A();
                break;
            default:
                viewPropertyAnimator.setListener(null);
                nk3Var.u(hh9Var);
                nk3Var.v.remove(hh9Var);
                nk3Var.A();
                View view = hh9Var.a;
                if (view instanceof ki3) {
                    ((ki3) view).setMoving(false);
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

    public qn3(nk3 nk3Var, hh9 hh9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = nk3Var;
        this.b = hh9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }
}
