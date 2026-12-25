// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fu8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gu8 b;

    public /* synthetic */ fu8(gu8 gu8Var, byte b) {
        this.a = b;
        this.b = gu8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gu8 gu8Var = this.b;
        switch (b) {
            case 0:
                gu8Var.h = false;
                gu8Var.a = gu8Var.c;
                gu8Var.invalidate();
                int i = gu8Var.N;
                if (i >= 0) {
                    gu8Var.b(i);
                    gu8Var.N = -1;
                    break;
                }
                break;
            default:
                gu8Var.n = false;
                gu8Var.h = false;
                gu8Var.invalidate();
                int i2 = gu8Var.N;
                if (i2 >= 0) {
                    gu8Var.b(i2);
                    gu8Var.N = -1;
                }
                gu8Var.a();
                break;
        }
    }
}
