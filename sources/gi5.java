// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gi5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ hi5 c;

    public /* synthetic */ gi5(hi5 hi5Var, boolean z, byte b) {
        this.a = b;
        this.c = hi5Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        hh1 hh1Var;
        pv pvVar;
        byte b = this.a;
        boolean z = this.b;
        hi5 hi5Var = this.c;
        switch (b) {
            case 0:
                f = z ? 1.0f : 0.0f;
                hi5Var.x = f;
                hi5Var.e.setTranslationY(f * pm.M(48.0f));
                hi5Var.e.setPadding(0, 0, 0, (int) (hi5Var.x * pm.M(48.0f)));
                break;
            default:
                f = z ? 1.0f : 0.0f;
                hi5Var.I = f;
                hi5Var.n.setScaleX(pm.V1(0.95f, 1.0f, f));
                hi5Var.n.setScaleY(pm.V1(0.95f, 1.0f, hi5Var.I));
                ur1 ur1Var = hi5Var.f;
                if (ur1Var != null && (hh1Var = ur1Var.a) != null && (pvVar = hh1Var.e4) != null) {
                    pvVar.setScaleX(pm.V1(1.0f, 0.95f, hi5Var.I));
                    hi5Var.f.a.e4.setScaleY(pm.V1(1.0f, 0.95f, hi5Var.I));
                }
                hi5Var.h.setAlpha(hi5Var.I);
                if (!z) {
                    hi5Var.h.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
