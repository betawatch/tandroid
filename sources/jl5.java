// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jl5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ kl5 c;

    public /* synthetic */ jl5(kl5 kl5Var, boolean z, byte b) {
        this.a = b;
        this.c = kl5Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        wh1 wh1Var;
        ov ovVar;
        byte b = this.a;
        boolean z = this.b;
        kl5 kl5Var = this.c;
        switch (b) {
            case 0:
                f = z ? 1.0f : 0.0f;
                kl5Var.x = f;
                kl5Var.e.setTranslationY(f * nm.M(48.0f));
                kl5Var.e.setPadding(0, 0, 0, (int) (kl5Var.x * nm.M(48.0f)));
                break;
            default:
                f = z ? 1.0f : 0.0f;
                kl5Var.I = f;
                kl5Var.n.setScaleX(nm.V1(0.95f, 1.0f, f));
                kl5Var.n.setScaleY(nm.V1(0.95f, 1.0f, kl5Var.I));
                ps1 ps1Var = kl5Var.f;
                if (ps1Var != null && (wh1Var = ps1Var.a) != null && (ovVar = wh1Var.e4) != null) {
                    ovVar.setScaleX(nm.V1(1.0f, 0.95f, kl5Var.I));
                    kl5Var.f.a.e4.setScaleY(nm.V1(1.0f, 0.95f, kl5Var.I));
                }
                kl5Var.h.setAlpha(kl5Var.I);
                if (!z) {
                    kl5Var.h.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
