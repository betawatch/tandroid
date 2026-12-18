// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class az4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bz4 b;

    public /* synthetic */ az4(bz4 bz4Var, byte b) {
        this.a = b;
        this.b = bz4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bz4 bz4Var = this.b;
        switch (b) {
            case 0:
                int[] iArr = bz4Var.M;
                bz4Var.L = iArr;
                bz4Var.N = 0.0f;
                bz4Var.c(iArr, 0);
                if (bz4Var.isAttachedToWindow()) {
                    cm.g3(bz4Var.Q, 2000L);
                    break;
                }
                break;
            default:
                bz4Var.V = 1.0f;
                bz4Var.invalidate();
                break;
        }
    }
}
