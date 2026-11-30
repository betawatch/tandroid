// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class rf5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ sf5 c;

    public /* synthetic */ rf5(sf5 sf5Var, boolean z, byte b) {
        this.a = b;
        this.c = sf5Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        jv1 jv1Var;
        fu fuVar;
        byte b = this.a;
        boolean z = this.b;
        sf5 sf5Var = this.c;
        switch (b) {
            case 0:
                f = z ? 1.0f : 0.0f;
                sf5Var.x = f;
                sf5Var.e.setTranslationY(f * gl.M(48.0f));
                sf5Var.e.setPadding(0, 0, 0, (int) (sf5Var.x * gl.M(48.0f)));
                break;
            default:
                f = z ? 1.0f : 0.0f;
                sf5Var.F = f;
                sf5Var.n.setScaleX(gl.S1(0.95f, 1.0f, f));
                sf5Var.n.setScaleY(gl.S1(0.95f, 1.0f, sf5Var.F));
                lr1 lr1Var = sf5Var.f;
                if (lr1Var != null && (jv1Var = lr1Var.a) != null && (fuVar = jv1Var.a4) != null) {
                    fuVar.setScaleX(gl.S1(1.0f, 0.95f, sf5Var.F));
                    sf5Var.f.a.a4.setScaleY(gl.S1(1.0f, 0.95f, sf5Var.F));
                }
                sf5Var.h.setAlpha(sf5Var.F);
                if (!z) {
                    sf5Var.h.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
