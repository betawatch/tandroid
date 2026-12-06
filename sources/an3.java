// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class an3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ef9 b;
    public final /* synthetic */ View c;
    public final /* synthetic */ ViewPropertyAnimator d;
    public final /* synthetic */ wj3 e;

    public an3(wj3 wj3Var, ef9 ef9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = wj3Var;
        this.b = ef9Var;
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
        ef9 ef9Var = this.b;
        wj3 wj3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.c.setAlpha(1.0f);
                wj3Var.d(ef9Var);
                wj3Var.x.remove(ef9Var);
                wj3Var.A();
                break;
            default:
                viewPropertyAnimator.setListener(null);
                wj3Var.u(ef9Var);
                wj3Var.v.remove(ef9Var);
                wj3Var.A();
                View view = ef9Var.a;
                if (view instanceof sh3) {
                    ((sh3) view).setMoving(false);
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

    public an3(wj3 wj3Var, ef9 ef9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = wj3Var;
        this.b = ef9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }
}
