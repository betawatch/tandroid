// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class il3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ub9 b;
    public final /* synthetic */ ag3 c;
    public final /* synthetic */ ei3 d;

    public /* synthetic */ il3(ei3 ei3Var, ub9 ub9Var, ag3 ag3Var, byte b) {
        this.a = b;
        this.d = ei3Var;
        this.b = ub9Var;
        this.c = ag3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ub9 ub9Var = this.b;
        ei3 ei3Var = this.d;
        ag3 ag3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                ag3Var.setClipProgress(0.0f);
                ag3Var.setElevation(0.0f);
                ei3Var.d(ub9Var);
                ei3Var.x.remove(ub9Var);
                ei3Var.A();
                break;
            default:
                animator.removeAllListeners();
                ag3Var.setClipProgress(0.0f);
                ag3Var.setElevation(0.0f);
                ei3Var.d(ub9Var);
                ei3Var.x.remove(ub9Var);
                ei3Var.A();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        ei3 ei3Var = this.d;
        switch (b) {
            case 0:
                ei3Var.y();
                break;
            default:
                ei3Var.y();
                break;
        }
    }
}
