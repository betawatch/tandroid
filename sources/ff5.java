// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ff5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fe5 b;
    public final /* synthetic */ hf5 c;

    public /* synthetic */ ff5(hf5 hf5Var, fe5 fe5Var, byte b) {
        this.a = b;
        this.c = hf5Var;
        this.b = fe5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hf5 hf5Var = this.c;
        fe5 fe5Var = this.b;
        switch (b) {
            case 0:
                hf5Var.O0 = null;
                fe5Var.F = false;
                fe5 fe5Var2 = hf5Var.F;
                if (fe5Var2 != null) {
                    if (fe5Var2.getParent() != null) {
                        hf5Var.removeView(hf5Var.F);
                        hf5Var.F.e();
                    }
                    hf5Var.F = null;
                    break;
                }
                break;
            case 1:
                hf5Var.y.e();
                hf5Var.r = null;
                fe5Var.r = false;
                if (!hf5Var.b) {
                    hf5Var.d();
                    hf5Var.E = null;
                    hf5Var.d = 0L;
                }
                hf5Var.c = hf5Var.b ? 1.0f : 0.0f;
                hf5Var.j();
                hf5Var.g(false);
                if (!hf5Var.b) {
                    hf5Var.l0.setVisibility(8);
                    hf5Var.m0.setVisibility(8);
                    hf5Var.f0.setVisibility(8);
                    hf5Var.g0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (fe5Var.getParent() != null) {
                    hf5Var.removeView(fe5Var);
                    fe5Var.e();
                    break;
                }
                break;
            default:
                if (fe5Var.getParent() != null) {
                    hf5Var.removeView(fe5Var);
                    fe5Var.e();
                    break;
                }
                break;
        }
    }
}
