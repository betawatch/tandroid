// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class lm3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ rc9 b;
    public final /* synthetic */ View c;
    public final /* synthetic */ ViewPropertyAnimator d;
    public final /* synthetic */ kj3 e;

    public lm3(kj3 kj3Var, rc9 rc9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = kj3Var;
        this.b = rc9Var;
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
        rc9 rc9Var = this.b;
        kj3 kj3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.c.setAlpha(1.0f);
                kj3Var.d(rc9Var);
                kj3Var.x.remove(rc9Var);
                kj3Var.A();
                break;
            default:
                viewPropertyAnimator.setListener(null);
                kj3Var.u(rc9Var);
                kj3Var.v.remove(rc9Var);
                kj3Var.A();
                View view = rc9Var.a;
                if (view instanceof hh3) {
                    ((hh3) view).setMoving(false);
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

    public lm3(kj3 kj3Var, rc9 rc9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = kj3Var;
        this.b = rc9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }
}
