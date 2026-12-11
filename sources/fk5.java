// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class fk5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ gk5 c;

    public /* synthetic */ fk5(gk5 gk5Var, boolean z, byte b) {
        this.a = b;
        this.c = gk5Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        ow1 ow1Var;
        bv bvVar;
        byte b = this.a;
        boolean z = this.b;
        gk5 gk5Var = this.c;
        switch (b) {
            case 0:
                f = z ? 1.0f : 0.0f;
                gk5Var.x = f;
                gk5Var.e.setTranslationY(f * am.M(48.0f));
                gk5Var.e.setPadding(0, 0, 0, (int) (gk5Var.x * am.M(48.0f)));
                break;
            default:
                f = z ? 1.0f : 0.0f;
                gk5Var.F = f;
                gk5Var.n.setScaleX(am.U1(0.95f, 1.0f, f));
                gk5Var.n.setScaleY(am.U1(0.95f, 1.0f, gk5Var.F));
                ss1 ss1Var = gk5Var.f;
                if (ss1Var != null && (ow1Var = ss1Var.a) != null && (bvVar = ow1Var.a4) != null) {
                    bvVar.setScaleX(am.U1(1.0f, 0.95f, gk5Var.F));
                    gk5Var.f.a.a4.setScaleY(am.U1(1.0f, 0.95f, gk5Var.F));
                }
                gk5Var.h.setAlpha(gk5Var.F);
                if (!z) {
                    gk5Var.h.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
