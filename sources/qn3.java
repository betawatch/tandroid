// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class qn3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ cj9 b;
    public final /* synthetic */ View c;
    public final /* synthetic */ ViewPropertyAnimator d;
    public final /* synthetic */ mk3 e;

    public qn3(mk3 mk3Var, cj9 cj9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = mk3Var;
        this.b = cj9Var;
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
        cj9 cj9Var = this.b;
        mk3 mk3Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.c.setAlpha(1.0f);
                mk3Var.d(cj9Var);
                mk3Var.x.remove(cj9Var);
                mk3Var.A();
                break;
            default:
                viewPropertyAnimator.setListener(null);
                mk3Var.u(cj9Var);
                mk3Var.v.remove(cj9Var);
                mk3Var.A();
                View view = cj9Var.a;
                if (view instanceof ii3) {
                    ((ii3) view).setMoving(false);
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

    public qn3(mk3 mk3Var, cj9 cj9Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = mk3Var;
        this.b = cj9Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    private final void a(Animator animator) {
    }
}
