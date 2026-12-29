// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class aw4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw4 b;

    public /* synthetic */ aw4(bw4 bw4Var, byte b) {
        this.a = b;
        this.b = bw4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bw4 bw4Var = this.b;
        switch (b) {
            case 0:
                int[] iArr = bw4Var.Q;
                bw4Var.P = iArr;
                bw4Var.R = 0.0f;
                bw4Var.c(iArr, 0);
                if (bw4Var.isAttachedToWindow()) {
                    nm.i3(bw4Var.U, 2000L);
                    break;
                }
                break;
            default:
                bw4Var.c0 = 1.0f;
                bw4Var.invalidate();
                break;
        }
    }
}
