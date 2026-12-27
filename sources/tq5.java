// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tq5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ uq5 c;

    public /* synthetic */ tq5(uq5 uq5Var, boolean z, byte b) {
        this.a = b;
        this.c = uq5Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        yx1 yx1Var;
        cw cwVar;
        byte b = this.a;
        boolean z = this.b;
        uq5 uq5Var = this.c;
        switch (b) {
            case 0:
                f = z ? 1.0f : 0.0f;
                uq5Var.x = f;
                uq5Var.e.setTranslationY(f * an.M(48.0f));
                uq5Var.e.setPadding(0, 0, 0, (int) (uq5Var.x * an.M(48.0f)));
                break;
            default:
                f = z ? 1.0f : 0.0f;
                uq5Var.I = f;
                uq5Var.n.setScaleX(an.V1(0.95f, 1.0f, f));
                uq5Var.n.setScaleY(an.V1(0.95f, 1.0f, uq5Var.I));
                zt1 zt1Var = uq5Var.f;
                if (zt1Var != null && (yx1Var = zt1Var.a) != null && (cwVar = yx1Var.e4) != null) {
                    cwVar.setScaleX(an.V1(1.0f, 0.95f, uq5Var.I));
                    uq5Var.f.a.e4.setScaleY(an.V1(1.0f, 0.95f, uq5Var.I));
                }
                uq5Var.h.setAlpha(uq5Var.I);
                if (!z) {
                    uq5Var.h.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
