// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class to8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uo8 b;

    public /* synthetic */ to8(uo8 uo8Var, byte b) {
        this.a = b;
        this.b = uo8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uo8 uo8Var = this.b;
        switch (b) {
            case 0:
                uo8Var.h = false;
                uo8Var.a = uo8Var.c;
                uo8Var.invalidate();
                int i = uo8Var.K;
                if (i >= 0) {
                    uo8Var.b(i);
                    uo8Var.K = -1;
                    break;
                }
                break;
            default:
                uo8Var.n = false;
                uo8Var.h = false;
                uo8Var.invalidate();
                int i2 = uo8Var.K;
                if (i2 >= 0) {
                    uo8Var.b(i2);
                    uo8Var.K = -1;
                }
                uo8Var.a();
                break;
        }
    }
}
