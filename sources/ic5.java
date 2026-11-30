// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ic5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hb5 b;
    public final /* synthetic */ kc5 c;

    public /* synthetic */ ic5(kc5 kc5Var, hb5 hb5Var, byte b) {
        this.a = b;
        this.c = kc5Var;
        this.b = hb5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kc5 kc5Var = this.c;
        hb5 hb5Var = this.b;
        switch (b) {
            case 0:
                kc5Var.O0 = null;
                hb5Var.F = false;
                hb5 hb5Var2 = kc5Var.F;
                if (hb5Var2 != null) {
                    if (hb5Var2.getParent() != null) {
                        kc5Var.removeView(kc5Var.F);
                        kc5Var.F.e();
                    }
                    kc5Var.F = null;
                    break;
                }
                break;
            case 1:
                kc5Var.y.e();
                kc5Var.r = null;
                hb5Var.r = false;
                if (!kc5Var.b) {
                    kc5Var.d();
                    kc5Var.E = null;
                    kc5Var.d = 0L;
                }
                kc5Var.c = kc5Var.b ? 1.0f : 0.0f;
                kc5Var.j();
                kc5Var.g(false);
                if (!kc5Var.b) {
                    kc5Var.l0.setVisibility(8);
                    kc5Var.m0.setVisibility(8);
                    kc5Var.f0.setVisibility(8);
                    kc5Var.g0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (hb5Var.getParent() != null) {
                    kc5Var.removeView(hb5Var);
                    hb5Var.e();
                    break;
                }
                break;
            default:
                if (hb5Var.getParent() != null) {
                    kc5Var.removeView(hb5Var);
                    hb5Var.e();
                    break;
                }
                break;
        }
    }
}
