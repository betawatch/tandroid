// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qn3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ bh9 b;
    public final /* synthetic */ View c;
    public final /* synthetic */ ViewPropertyAnimator d;
    public final /* synthetic */ mk3 e;

    public qn3(mk3 mk3Var, bh9 bh9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = mk3Var;
        this.b = bh9Var;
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
        bh9 bh9Var = this.b;
        mk3 mk3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.c.setAlpha(1.0f);
                mk3Var.d(bh9Var);
                mk3Var.x.remove(bh9Var);
                mk3Var.A();
                break;
            default:
                viewPropertyAnimator.setListener(null);
                mk3Var.u(bh9Var);
                mk3Var.v.remove(bh9Var);
                mk3Var.A();
                View view = bh9Var.a;
                if (view instanceof ji3) {
                    ((ji3) view).setMoving(false);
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

    public qn3(mk3 mk3Var, bh9 bh9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = mk3Var;
        this.b = bh9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }
}
