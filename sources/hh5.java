// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class hh5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jh5 b;

    public /* synthetic */ hh5(jh5 jh5Var, byte b) {
        this.a = b;
        this.b = jh5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jh5 jh5Var = this.b;
        switch (b) {
            case 0:
                jh5Var.F = false;
                jh5Var.invalidate();
                break;
            case 1:
                ih5 ih5Var = jh5Var.b0;
                float f = jh5Var.W ? 0.0f : 1.0f;
                jh5Var.a0 = f;
                ih5Var.setAlpha(f);
                ih5Var.setVisibility(jh5Var.W ? 8 : 0);
                jh5Var.a.invalidate();
                break;
            case 2:
                super.onAnimationEnd(animator);
                jh5Var.H0 = null;
                fh5 fh5Var = jh5Var.a;
                fh5Var.setRotationY(0.0f);
                if (!jh5Var.I0) {
                    fh5Var.d.a();
                    break;
                }
                break;
            case 3:
                jh5Var.F = false;
                break;
            default:
                jh5Var.F = false;
                break;
        }
    }
}
