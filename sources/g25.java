// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class g25 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j25 b;

    public /* synthetic */ g25(j25 j25Var, byte b) {
        this.a = b;
        this.b = j25Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j25 j25Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                j25Var.b.d = 0.0f;
                j25Var.h0 = null;
                j25Var.j(j25Var.P);
                break;
            case 1:
                super.onAnimationEnd(animator);
                j25Var.b.d = 0.0f;
                j25Var.h0 = null;
                j25Var.j(j25Var.P);
                break;
            case 2:
                super.onAnimationEnd(animator);
                j25Var.b.d = 0.0f;
                j25Var.h0 = null;
                j25Var.j(j25Var.P);
                break;
            default:
                super.onAnimationEnd(animator);
                j25Var.b.d = 0.0f;
                j25Var.h0 = null;
                j25Var.j(j25Var.P);
                break;
        }
    }
}
