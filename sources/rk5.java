// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class rk5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tk5 b;

    public /* synthetic */ rk5(tk5 tk5Var, byte b) {
        this.a = b;
        this.b = tk5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tk5 tk5Var = this.b;
        switch (b) {
            case 0:
                if (tk5Var.c0 == animator) {
                    tk5Var.c0 = null;
                    tk5Var.b();
                    break;
                }
                break;
            default:
                if (tk5Var.b0 == animator) {
                    tk5Var.b0 = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                sk5 sk5Var = this.b.a0;
                if (sk5Var != null) {
                    ((sl8) sk5Var).a.f0.requestLayout();
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
