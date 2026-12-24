// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class f05 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g05 b;

    public /* synthetic */ f05(g05 g05Var, byte b) {
        this.a = b;
        this.b = g05Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        g05 g05Var = this.b;
        switch (b) {
            case 0:
                int[] iArr = g05Var.Q;
                g05Var.P = iArr;
                g05Var.R = 0.0f;
                g05Var.c(iArr, 0);
                if (g05Var.isAttachedToWindow()) {
                    cn.h3(g05Var.U, 2000L);
                    break;
                }
                break;
            default:
                g05Var.c0 = 1.0f;
                g05Var.invalidate();
                break;
        }
    }
}
