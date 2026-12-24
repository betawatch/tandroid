// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kd8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bm9 b;

    public /* synthetic */ kd8(bm9 bm9Var, byte b) {
        this.a = b;
        this.b = bm9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bm9 bm9Var = this.b;
        switch (b) {
            case 0:
                cn.F2(bm9Var);
                break;
            case 1:
                super.onAnimationEnd(animator);
                bm9Var.P0.e();
                break;
            default:
                super.onAnimationEnd(animator);
                bm9Var.U = null;
                bm9Var.r0 = 0.0f;
                bm9Var.p0 = null;
                bm9Var.invalidate();
                break;
        }
    }
}
