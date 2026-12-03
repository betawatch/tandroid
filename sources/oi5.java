// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class oi5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ pi5 c;

    public /* synthetic */ oi5(pi5 pi5Var, boolean z, byte b) {
        this.a = b;
        this.c = pi5Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        jw1 jw1Var;
        su suVar;
        byte b = this.a;
        boolean z = this.b;
        pi5 pi5Var = this.c;
        switch (b) {
            case 0:
                f = z ? 1.0f : 0.0f;
                pi5Var.x = f;
                pi5Var.e.setTranslationY(f * pl.M(48.0f));
                pi5Var.e.setPadding(0, 0, 0, (int) (pi5Var.x * pl.M(48.0f)));
                break;
            default:
                f = z ? 1.0f : 0.0f;
                pi5Var.F = f;
                pi5Var.n.setScaleX(pl.T1(0.95f, 1.0f, f));
                pi5Var.n.setScaleY(pl.T1(0.95f, 1.0f, pi5Var.F));
                ks1 ks1Var = pi5Var.f;
                if (ks1Var != null && (jw1Var = ks1Var.a) != null && (suVar = jw1Var.a4) != null) {
                    suVar.setScaleX(pl.T1(1.0f, 0.95f, pi5Var.F));
                    pi5Var.f.a.a4.setScaleY(pl.T1(1.0f, 0.95f, pi5Var.F));
                }
                pi5Var.h.setAlpha(pi5Var.F);
                if (!z) {
                    pi5Var.h.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
