// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mn5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nm5 b;
    public final /* synthetic */ on5 c;

    public /* synthetic */ mn5(on5 on5Var, nm5 nm5Var, byte b) {
        this.a = b;
        this.c = on5Var;
        this.b = nm5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        on5 on5Var = this.c;
        nm5 nm5Var = this.b;
        switch (b) {
            case 0:
                on5Var.R0 = null;
                nm5Var.I = false;
                nm5 nm5Var2 = on5Var.I;
                if (nm5Var2 != null) {
                    if (nm5Var2.getParent() != null) {
                        on5Var.removeView(on5Var.I);
                        on5Var.I.e();
                    }
                    on5Var.I = null;
                    break;
                }
                break;
            case 1:
                on5Var.y.e();
                on5Var.r = null;
                nm5Var.r = false;
                if (!on5Var.b) {
                    on5Var.d();
                    on5Var.H = null;
                    on5Var.d = 0L;
                }
                on5Var.c = on5Var.b ? 1.0f : 0.0f;
                on5Var.j();
                on5Var.g(false);
                if (!on5Var.b) {
                    on5Var.o0.setVisibility(8);
                    on5Var.p0.setVisibility(8);
                    on5Var.i0.setVisibility(8);
                    on5Var.j0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (nm5Var.getParent() != null) {
                    on5Var.removeView(nm5Var);
                    nm5Var.e();
                    break;
                }
                break;
            default:
                if (nm5Var.getParent() != null) {
                    on5Var.removeView(nm5Var);
                    nm5Var.e();
                    break;
                }
                break;
        }
    }
}
