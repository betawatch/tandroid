// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fi5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nh5 b;
    public final /* synthetic */ hi5 c;

    public /* synthetic */ fi5(hi5 hi5Var, nh5 nh5Var, byte b) {
        this.a = b;
        this.c = hi5Var;
        this.b = nh5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hi5 hi5Var = this.c;
        nh5 nh5Var = this.b;
        switch (b) {
            case 0:
                hi5Var.R0 = null;
                nh5Var.I = false;
                nh5 nh5Var2 = hi5Var.I;
                if (nh5Var2 != null) {
                    if (nh5Var2.getParent() != null) {
                        hi5Var.removeView(hi5Var.I);
                        hi5Var.I.e();
                    }
                    hi5Var.I = null;
                    break;
                }
                break;
            case 1:
                hi5Var.y.e();
                hi5Var.r = null;
                nh5Var.r = false;
                if (!hi5Var.b) {
                    hi5Var.d();
                    hi5Var.H = null;
                    hi5Var.d = 0L;
                }
                hi5Var.c = hi5Var.b ? 1.0f : 0.0f;
                hi5Var.j();
                hi5Var.g(false);
                if (!hi5Var.b) {
                    hi5Var.o0.setVisibility(8);
                    hi5Var.p0.setVisibility(8);
                    hi5Var.i0.setVisibility(8);
                    hi5Var.j0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (nh5Var.getParent() != null) {
                    hi5Var.removeView(nh5Var);
                    nh5Var.e();
                    break;
                }
                break;
            default:
                if (nh5Var.getParent() != null) {
                    hi5Var.removeView(nh5Var);
                    nh5Var.e();
                    break;
                }
                break;
        }
    }
}
