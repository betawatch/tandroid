// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ne5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg5 b;
    public final /* synthetic */ uf5 c;

    public /* synthetic */ ne5(uf5 uf5Var, vg5 vg5Var, byte b) {
        this.a = b;
        this.c = uf5Var;
        this.b = vg5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uf5 uf5Var = this.c;
        vg5 vg5Var = this.b;
        switch (b) {
            case 0:
                if (vg5Var.getParent() != null) {
                    uf5Var.b.removeView(vg5Var);
                    break;
                }
                break;
            default:
                if (vg5Var.getParent() != null) {
                    uf5Var.b.removeView(vg5Var);
                    break;
                }
                break;
        }
    }
}
