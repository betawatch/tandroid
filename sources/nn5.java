// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nn5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ on5 b;

    public /* synthetic */ nn5(on5 on5Var, byte b) {
        this.a = b;
        this.b = on5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        on5 on5Var = this.b;
        switch (b) {
            case 0:
                on5Var.R0 = null;
                on5Var.H.I = false;
                nm5 nm5Var = on5Var.I;
                if (nm5Var != null) {
                    if (nm5Var.getParent() != null) {
                        on5Var.removeView(on5Var.I);
                        on5Var.I.e();
                    }
                    on5Var.I = null;
                    break;
                }
                break;
            case 1:
                super.onAnimationEnd(animator);
                on5Var.N0 = null;
                on5Var.M0 = 0.0f;
                on5Var.invalidate();
                break;
            default:
                on5Var.F0 = null;
                on5Var.C0 = 1.0f;
                on5Var.v0 = 0.0f;
                on5Var.w0 = 0.0f;
                on5Var.invalidate();
                break;
        }
    }
}
