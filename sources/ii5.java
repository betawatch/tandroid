// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ii5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jh5 b;
    public final /* synthetic */ ki5 c;

    public /* synthetic */ ii5(ki5 ki5Var, jh5 jh5Var, byte b) {
        this.a = b;
        this.c = ki5Var;
        this.b = jh5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ki5 ki5Var = this.c;
        jh5 jh5Var = this.b;
        switch (b) {
            case 0:
                ki5Var.O0 = null;
                jh5Var.F = false;
                jh5 jh5Var2 = ki5Var.F;
                if (jh5Var2 != null) {
                    if (jh5Var2.getParent() != null) {
                        ki5Var.removeView(ki5Var.F);
                        ki5Var.F.e();
                    }
                    ki5Var.F = null;
                    break;
                }
                break;
            case 1:
                ki5Var.y.e();
                ki5Var.r = null;
                jh5Var.r = false;
                if (!ki5Var.b) {
                    ki5Var.d();
                    ki5Var.E = null;
                    ki5Var.d = 0L;
                }
                ki5Var.c = ki5Var.b ? 1.0f : 0.0f;
                ki5Var.j();
                ki5Var.g(false);
                if (!ki5Var.b) {
                    ki5Var.l0.setVisibility(8);
                    ki5Var.m0.setVisibility(8);
                    ki5Var.f0.setVisibility(8);
                    ki5Var.g0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (jh5Var.getParent() != null) {
                    ki5Var.removeView(jh5Var);
                    jh5Var.e();
                    break;
                }
                break;
            default:
                if (jh5Var.getParent() != null) {
                    ki5Var.removeView(jh5Var);
                    jh5Var.e();
                    break;
                }
                break;
        }
    }
}
