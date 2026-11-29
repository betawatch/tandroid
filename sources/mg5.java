// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class mg5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ng5 c;

    public /* synthetic */ mg5(ng5 ng5Var, boolean z, byte b) {
        this.a = b;
        this.c = ng5Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        gw1 gw1Var;
        fv fvVar;
        byte b = this.a;
        boolean z = this.b;
        ng5 ng5Var = this.c;
        switch (b) {
            case 0:
                f = z ? 1.0f : 0.0f;
                ng5Var.x = f;
                ng5Var.e.setTranslationY(f * hm.L(48.0f));
                ng5Var.e.setPadding(0, 0, 0, (int) (ng5Var.x * hm.L(48.0f)));
                break;
            default:
                f = z ? 1.0f : 0.0f;
                ng5Var.F = f;
                ng5Var.n.setScaleX(hm.R1(0.95f, 1.0f, f));
                ng5Var.n.setScaleY(hm.R1(0.95f, 1.0f, ng5Var.F));
                js1 js1Var = ng5Var.f;
                if (js1Var != null && (gw1Var = js1Var.a) != null && (fvVar = gw1Var.a4) != null) {
                    fvVar.setScaleX(hm.R1(1.0f, 0.95f, ng5Var.F));
                    ng5Var.f.a.a4.setScaleY(hm.R1(1.0f, 0.95f, ng5Var.F));
                }
                ng5Var.h.setAlpha(ng5Var.F);
                if (!z) {
                    ng5Var.h.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
