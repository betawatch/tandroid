// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class br3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ qo9 b;
    public final /* synthetic */ View c;
    public final /* synthetic */ ViewPropertyAnimator d;
    public final /* synthetic */ xn3 e;

    public br3(xn3 xn3Var, qo9 qo9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = xn3Var;
        this.b = qo9Var;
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
        qo9 qo9Var = this.b;
        xn3 xn3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.c.setAlpha(1.0f);
                xn3Var.d(qo9Var);
                xn3Var.x.remove(qo9Var);
                xn3Var.A();
                break;
            default:
                viewPropertyAnimator.setListener(null);
                xn3Var.u(qo9Var);
                xn3Var.v.remove(qo9Var);
                xn3Var.A();
                View view = qo9Var.a;
                if (view instanceof ul3) {
                    ((ul3) view).setMoving(false);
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

    public br3(xn3 xn3Var, qo9 qo9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = xn3Var;
        this.b = qo9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }
}
