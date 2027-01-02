// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kg5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ lg5 c;

    public /* synthetic */ kg5(lg5 lg5Var, boolean z, byte b) {
        this.a = b;
        this.c = lg5Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        bh1 bh1Var;
        pv pvVar;
        byte b = this.a;
        boolean z = this.b;
        lg5 lg5Var = this.c;
        switch (b) {
            case 0:
                f = z ? 1.0f : 0.0f;
                lg5Var.x = f;
                lg5Var.e.setTranslationY(f * pm.M(48.0f));
                lg5Var.e.setPadding(0, 0, 0, (int) (lg5Var.x * pm.M(48.0f)));
                break;
            default:
                f = z ? 1.0f : 0.0f;
                lg5Var.I = f;
                lg5Var.n.setScaleX(pm.V1(0.95f, 1.0f, f));
                lg5Var.n.setScaleY(pm.V1(0.95f, 1.0f, lg5Var.I));
                mr1 mr1Var = lg5Var.f;
                if (mr1Var != null && (bh1Var = mr1Var.a) != null && (pvVar = bh1Var.e4) != null) {
                    pvVar.setScaleX(pm.V1(1.0f, 0.95f, lg5Var.I));
                    lg5Var.f.a.e4.setScaleY(pm.V1(1.0f, 0.95f, lg5Var.I));
                }
                lg5Var.h.setAlpha(lg5Var.I);
                if (!z) {
                    lg5Var.h.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
