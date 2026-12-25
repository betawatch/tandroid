// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class d05 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e05 b;

    public /* synthetic */ d05(e05 e05Var, byte b) {
        this.a = b;
        this.b = e05Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        e05 e05Var = this.b;
        switch (b) {
            case 0:
                int[] iArr = e05Var.Q;
                e05Var.P = iArr;
                e05Var.R = 0.0f;
                e05Var.c(iArr, 0);
                if (e05Var.isAttachedToWindow()) {
                    cn.h3(e05Var.U, 2000L);
                    break;
                }
                break;
            default:
                e05Var.c0 = 1.0f;
                e05Var.invalidate();
                break;
        }
    }
}
